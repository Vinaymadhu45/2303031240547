package com.loggingmiddleware.logging_middleware.dto;

import lombok.Data;

@Data
public class RegisterResponse {

    private String email;
    private String name;
    private String rollNo;
    private String accessCode;
    private String clientID;
    private String clientSecret;

}