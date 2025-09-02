package com.example.banking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.banking.dto.UserRegistrationDTO;
import com.example.banking.model.UserInfo;
import com.example.banking.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("/api/users")

public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    @ApiResponse(responseCode = "201", description = "User registered successfully")
    @ApiResponse(responseCode = "400", description = "Invalid input")
    public ResponseEntity<UserInfo> register(@RequestBody UserRegistrationDTO dto) {
        UserInfo user = userService.register(dto);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }
}