package com.my.auth.controller;

import com.my.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequiredArgsConstructor
@RestController
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public Object login(@RequestParam String userId, @RequestParam String password) {
        log.info("userId = {}, password = {}", userId, password);
        authService.findUser(userId, password);
        return "login called!!";
    }
}
