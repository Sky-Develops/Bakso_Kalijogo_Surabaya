package com.skydevelops.baksokalijogo.controller;

import com.skydevelops.baksokalijogo.common.response.SuccessResponse;
import com.skydevelops.baksokalijogo.dto.request.auth.GoogleAuthRequest;
import com.skydevelops.baksokalijogo.dto.request.auth.RefreshTokenRequest;
import com.skydevelops.baksokalijogo.dto.response.auth.AuthResponse;
import com.skydevelops.baksokalijogo.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Google OAuth2 + JWT Authentication")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/google")
    @Operation(summary = "Login with Google", description = "Receives Google ID Token from frontend, returns JWT tokens")
    public ResponseEntity<SuccessResponse<AuthResponse>> loginWithGoogle(
            @Valid @RequestBody GoogleAuthRequest request
    ) {
        AuthResponse response = authService.loginWithGoogle(request);
        return ResponseEntity.ok(new SuccessResponse<>("Login successful", response));
    }

    @PostMapping("/refresh")
    @Operation(summary = "Refresh Access Token", description = "Exchange a valid Refresh Token for a new Access Token")
    public ResponseEntity<SuccessResponse<AuthResponse>> refreshToken(
            @Valid @RequestBody RefreshTokenRequest request
    ) {
        AuthResponse response = authService.refreshToken(request);
        return ResponseEntity.ok(new SuccessResponse<>("Token refreshed successfully", response));
    }

    @PostMapping("/logout")
    @Operation(summary = "Logout", description = "Revoke the provided Refresh Token")
    public ResponseEntity<SuccessResponse<Void>> logout(
            @Valid @RequestBody RefreshTokenRequest request
    ) {
        authService.logout(request);
        return ResponseEntity.ok(new SuccessResponse<>("Logged out successfully", null));
    }
}
