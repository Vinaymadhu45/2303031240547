package com.vehicle.scheduler.service;

import com.vehicle.scheduler.dto.LogRequest;
import com.vehicle.scheduler.dto.LogResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
@Service
public class LoggingService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String LOG_URL =
            "http://4.224.186.213/evaluation-service/logs";

    public LogResponse log(String token,
                           String stack,
                           String level,
                           String packageName,
                           String message) {

        LogRequest request = new LogRequest();

        request.setStack(stack);
        request.setLevel(level);
        request.setPackageName(packageName);
        request.setMessage(message);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(token);

        HttpEntity<LogRequest> entity =
                new HttpEntity<>(request, headers);

        ResponseEntity<LogResponse> response =
                restTemplate.postForEntity(
                        LOG_URL,
                        entity,
                        LogResponse.class);

        return response.getBody();
    }
}