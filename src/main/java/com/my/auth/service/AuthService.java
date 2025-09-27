package com.my.auth.service;

import com.my.auth.domain.User;
import com.my.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;

    public void findUser(String userId, String password) {
        userRepository.findByUserId(userId).ifPresentOrElse(user -> {
            log.info("Login User: {}", user);
        },
        () -> {
            log.info("Login User not found");
        });
    }
}
