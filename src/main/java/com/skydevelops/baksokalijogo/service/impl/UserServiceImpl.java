package com.skydevelops.baksokalijogo.service.impl;

import com.skydevelops.baksokalijogo.dto.response.auth.UserResponse;
import com.skydevelops.baksokalijogo.entity.User;
import com.skydevelops.baksokalijogo.exception.ResourceNotFoundException;
import com.skydevelops.baksokalijogo.mapper.UserMapper;
import com.skydevelops.baksokalijogo.repository.UserRepository;
import com.skydevelops.baksokalijogo.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional(readOnly = true)
    public UserResponse getCurrentUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        log.debug("Fetching current user: {}", email);
        return userMapper.toResponse(user);
    }
}
