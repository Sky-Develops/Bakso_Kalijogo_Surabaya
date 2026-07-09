package com.skydevelops.baksokalijogo.service;

import com.skydevelops.baksokalijogo.dto.response.auth.UserResponse;

public interface UserService {

    UserResponse getCurrentUser(String email);
}
