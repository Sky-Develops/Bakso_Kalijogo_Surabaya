package com.skydevelops.baksokalijogo.dto.response.auth;

import com.skydevelops.baksokalijogo.enums.Role;
import lombok.Value;
import lombok.Builder;

import java.time.ZonedDateTime;
import java.util.UUID;

@Value
@Builder
public class UserResponse {
    private UUID id;
    private String name;
    private String email;
    private Role role;
    private String avatarUrl;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
