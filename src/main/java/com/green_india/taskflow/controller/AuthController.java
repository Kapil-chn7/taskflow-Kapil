/*
 * @Author: Kapil Chauhan
 * @Problem: 
 * @Started: Do not edit
 * @LastEdited: Do not edit
 */
package com.green_india.taskflow.controller;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.green_india.taskflow.model.AuthResponse;
import com.green_india.taskflow.model.LoginRequest;
import com.green_india.taskflow.model.RegisterRequest;
import com.green_india.taskflow.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;
    AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid@RequestBody RegisterRequest userRequest) {
        log.info("Register request received for email: {}", userRequest.getEmail());
        AuthResponse response = authService.registerUser(userRequest);
        log.info("Register successful for email: {}", userRequest.getEmail());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(201));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid@RequestBody LoginRequest loginRequest) {
        log.info("Login request received for email: {}", loginRequest.getEmail());
        AuthResponse response = authService.loginUser(loginRequest);
        log.info("Login successful for email: {}", loginRequest.getEmail());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(200));
    }
}
