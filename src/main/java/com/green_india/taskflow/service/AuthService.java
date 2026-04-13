/*
 * @Author: Kapil Chauhan
 * @Problem:
 * @Started: Do not edit
 * @LastEdited: Do not edit
 */
/*
 * @Author: Kapil Chauhan
 * @Problem:
 * @Started: Do not edit
 * @LastEdited: Do not edit
 */
package com.green_india.taskflow.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.green_india.taskflow.entity.Users;
import com.green_india.taskflow.model.AuthResponse;
import com.green_india.taskflow.model.LoginRequest;
import com.green_india.taskflow.model.RegisterRequest;
import com.green_india.taskflow.model.UserResponse;
import com.green_india.taskflow.repository.UserRepository;
import com.green_india.taskflow.util.CommonUtil;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private final CommonUtil commonUtil;
    private final UserRepository userRepo;

    AuthService(CommonUtil commonUtil, UserRepository userRepo){
        this.commonUtil = commonUtil;
        this.userRepo = userRepo;
    }

    public AuthResponse registerUser(RegisterRequest userRequest) {
        log.debug("registerUser request - name: {}, email: {}", userRequest.getUserName(), userRequest.getEmail());

        if(null != userRepo.findByEmail(userRequest.getEmail())){
            log.info("Register failed - email already exists: {}", userRequest.getEmail());
            throw new RuntimeException("User Already Registered");
        }

        String hashedPassword = commonUtil.hashPassword(userRequest.getPassword());

        Users userData = new Users();
        userData.setEmail(userRequest.getEmail());
        userData.setName(userRequest.getUserName());
        userData.setPassword(hashedPassword);
        userData.setCreatedAt(LocalDateTime.now());
        UUID registeredId = userRepo.save(userData).getId();
        log.debug("User saved to DB with id: {}", registeredId);

        String token = commonUtil.generateToken(registeredId, userRequest.getEmail());

        AuthResponse response = new AuthResponse();
        response.setToken(token);

        UserResponse userResponse = new UserResponse();
        userResponse.setEmail(userData.getEmail());
        userResponse.setName(userData.getName());
        userResponse.setId(registeredId);

        response.setUser(userResponse);
        log.debug("registerUser response - userId: {}, email: {}", registeredId, userRequest.getEmail());
        return response;
    }

    public AuthResponse loginUser(LoginRequest loginRequest) {
        log.debug("loginUser request - email: {}", loginRequest.getEmail());

        Users userExist = userRepo.findByEmail(loginRequest.getEmail());

        if(userExist == null || !commonUtil.checkPassword(loginRequest.getPassword(), userExist.getPassword())){
            log.info("Login failed - invalid credentials for email: {}", loginRequest.getEmail());
            throw new RuntimeException("invalid credentials");
        }

        String token = commonUtil.generateToken(userExist.getId(), userExist.getEmail());

        UserResponse userResponse = new UserResponse();
        userResponse.setId(userExist.getId());
        userResponse.setEmail(userExist.getEmail());
        userResponse.setName(userExist.getName());

        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUser(userResponse);

        log.debug("loginUser response - token issued for userId: {}, email: {}", userExist.getId(), loginRequest.getEmail());
        return response;
    }

}
