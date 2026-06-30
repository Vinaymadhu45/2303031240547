package com.loggingmiddleware.logging_middleware.service;

import com.loggingmiddleware.logging_middleware.dto.RegisterRequest;
import com.loggingmiddleware.logging_middleware.dto.RegisterResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RegistrationService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String REGISTER_URL =
            "http://4.224.186.213/evaluation-service/register";

    public RegisterResponse register(RegisterRequest request) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<RegisterRequest> entity =
                new HttpEntity<>(request, headers);

        ResponseEntity<RegisterResponse> response =
                restTemplate.postForEntity(
                        REGISTER_URL,
                        entity,
                        RegisterResponse.class);

        if (response.getBody() != null) {
            return response.getBody();
        }

        throw new RuntimeException("Registration failed.");
    }
}