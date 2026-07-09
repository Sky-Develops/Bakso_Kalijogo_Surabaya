package com.skydevelops.baksokalijogo.dto.response.auth;

import com.skydevelops.baksokalijogo.enums.Role;
import lombok.Builder;
import lombok.Value;

import java.util.UUID;

@Value
@Builder
public class AuthResponse {

    String accessToken;
    String refreshToken;
    @Builder.Default
    String tokenType = "Bearer";
    UserInfo user;

    @Value
    @Builder
    public static class UserInfo {
        UUID id;
        String name;
        String email;
        Role role;
        String avatarUrl;
    }
}
