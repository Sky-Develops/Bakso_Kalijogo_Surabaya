package com.skydevelops.baksokalijogo.service.impl;

import com.skydevelops.baksokalijogo.dto.request.auth.GoogleAuthRequest;
import com.skydevelops.baksokalijogo.dto.request.auth.RefreshTokenRequest;
import com.skydevelops.baksokalijogo.dto.response.auth.AuthResponse;
import com.skydevelops.baksokalijogo.entity.RefreshToken;
import com.skydevelops.baksokalijogo.entity.User;
import com.skydevelops.baksokalijogo.enums.Role;
import com.skydevelops.baksokalijogo.exception.BadRequestException;
import com.skydevelops.baksokalijogo.exception.UnauthorizedException;
import com.skydevelops.baksokalijogo.repository.RefreshTokenRepository;
import com.skydevelops.baksokalijogo.repository.UserRepository;
import com.skydevelops.baksokalijogo.security.google.GoogleTokenVerifier;
import com.skydevelops.baksokalijogo.security.jwt.JwtProperties;
import com.skydevelops.baksokalijogo.security.jwt.JwtProvider;
import com.skydevelops.baksokalijogo.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtProvider jwtProvider;
    private final JwtProperties jwtProperties;
    private final GoogleTokenVerifier googleTokenVerifier;

    @Override
    @Transactional
    public AuthResponse loginWithGoogle(GoogleAuthRequest request) {
        // 1. Verify Google ID Token
        GoogleTokenVerifier.GoogleUserInfo googleUserInfo;
        try {
            googleUserInfo = googleTokenVerifier.verify(request.getIdToken());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid Google token: " + e.getMessage());
        }

        if (!googleUserInfo.isEmailVerified()) {
            throw new BadRequestException("Google account email is not verified");
        }

        // 2. Upsert user (find by googleId, then by email, or create new)
        User user = userRepository.findByGoogleId(googleUserInfo.getGoogleId())
                .orElseGet(() -> userRepository.findByEmail(googleUserInfo.getEmail())
                        .map(existingUser -> {
                            // Link existing user with Google ID
                            existingUser.setGoogleId(googleUserInfo.getGoogleId());
                            if (existingUser.getAvatarUrl() == null) {
                                existingUser.setAvatarUrl(googleUserInfo.getPictureUrl());
                            }
                            return existingUser;
                        })
                        .orElseGet(() -> User.builder()
                                .name(googleUserInfo.getName())
                                .email(googleUserInfo.getEmail())
                                .googleId(googleUserInfo.getGoogleId())
                                .avatarUrl(googleUserInfo.getPictureUrl())
                                .role(Role.USER)
                                .build()));

        User savedUser = userRepository.save(user);
        log.info("User authenticated via Google: {}", savedUser.getEmail());

        // 3. Generate tokens
        return buildAuthResponse(savedUser);
    }

    @Override
    @Transactional
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(request.getRefreshToken())
                .orElseThrow(() -> new UnauthorizedException("Refresh token not found"));

        if (Boolean.TRUE.equals(refreshToken.getIsRevoked())) {
            throw new UnauthorizedException("Refresh token has been revoked");
        }

        if (refreshToken.getExpiresAt().isBefore(ZonedDateTime.now())) {
            throw new UnauthorizedException("Refresh token has expired");
        }

        User user = userRepository.findById(refreshToken.getUserId())
                .orElseThrow(() -> new UnauthorizedException("User not found for refresh token"));

        // Revoke old token and issue new ones
        refreshToken.setIsRevoked(true);
        refreshTokenRepository.save(refreshToken);

        log.info("Token refreshed for user: {}", user.getEmail());
        return buildAuthResponse(user);
    }

    @Override
    @Transactional
    public void logout(RefreshTokenRequest request) {
        refreshTokenRepository.findByToken(request.getRefreshToken())
                .ifPresent(token -> {
                    token.setIsRevoked(true);
                    refreshTokenRepository.save(token);
                    log.info("User logged out, token revoked for userId: {}", token.getUserId());
                });
    }

    private AuthResponse buildAuthResponse(User user) {
        String accessToken = jwtProvider.generateAccessToken(user.getEmail(), user.getRole().name());
        String rawRefreshToken = jwtProvider.generateRefreshToken();

        RefreshToken refreshTokenEntity = RefreshToken.builder()
                .userId(user.getId())
                .token(rawRefreshToken)
                .expiresAt(ZonedDateTime.now().plusSeconds(jwtProperties.getRefreshExpirationMs() / 1000))
                .isRevoked(false)
                .build();

        refreshTokenRepository.save(refreshTokenEntity);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(rawRefreshToken)
                .user(AuthResponse.UserInfo.builder()
                        .id(user.getId())
                        .name(user.getName())
                        .email(user.getEmail())
                        .role(user.getRole())
                        .avatarUrl(user.getAvatarUrl())
                        .build())
                .build();
    }
}
