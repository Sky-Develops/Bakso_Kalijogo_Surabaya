package com.skydevelops.baksokalijogo.service;

import com.skydevelops.baksokalijogo.dto.request.auth.GoogleAuthRequest;
import com.skydevelops.baksokalijogo.dto.request.auth.RefreshTokenRequest;
import com.skydevelops.baksokalijogo.dto.response.auth.AuthResponse;

public interface AuthService {

    AuthResponse loginWithGoogle(GoogleAuthRequest request);

    AuthResponse refreshToken(RefreshTokenRequest request);

    void logout(RefreshTokenRequest request);
}
