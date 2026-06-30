package com.loggingmiddleware.logging_middleware.controller;

import com.loggingmiddleware.logging_middleware.dto.*;
import com.loggingmiddleware.logging_middleware.service.AuthService;
import com.loggingmiddleware.logging_middleware.service.LoggingService;
import com.loggingmiddleware.logging_middleware.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private RegistrationService registrationService;

    @Autowired
    private AuthService authService;

    @Autowired
    private LoggingService loggingService;

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request) {

        return registrationService.register(request);
    }

    @PostMapping("/auth")
    public String authenticate(@RequestBody AuthRequest request) {

        return authService.getAccessToken(request);
    }

    @PostMapping("/log")
    public LogResponse log(
            @RequestHeader("Authorization") String token,
            @RequestBody LogRequest request) {

        return loggingService.log(
                token.replace("Bearer ", ""),
                request.getStack(),
                request.getLevel(),
                request.getPackageName(),
                request.getMessage()
        );
    }
}