package com.vehicle.scheduler.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import com.vehicle.scheduler.dto.AuthRequest;
import com.vehicle.scheduler.dto.AuthResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
@Service
public class AuthService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String AUTH_URL =
            "http://4.224.186.213/evaluation-service/auth";

    public String getAccessToken(AuthRequest authRequest) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<AuthRequest> request =
                new HttpEntity<>(authRequest, headers);

        ResponseEntity<AuthResponse> response =
                restTemplate.postForEntity(
                        AUTH_URL,
                        request,
                        AuthResponse.class);

        if (response.getBody() != null) {
            return response.getBody().getAccessToken();
        }

        throw new RuntimeException("Unable to generate access token");
    }
}