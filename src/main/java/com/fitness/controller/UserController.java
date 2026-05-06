package com.fitness.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.fitness.dto.EmailRequest;
import com.fitness.dto.EmailResponse;
import com.fitness.dto.MessageResponse;
import com.fitness.dto.UserProfileResponse;
import com.fitness.dto.UserRequest;
import com.fitness.dto.UserUpdateRequest;
import com.fitness.model.User;
import com.fitness.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public MessageResponse registerUser(@Valid @RequestBody UserRequest request) {

        User user = userService.registerUser(request);

        String message = "User registered successfully with userId " 
                + user.getUserId()
                + " and goals created";

        return new MessageResponse(message);
    }
    
    @PatchMapping
    public MessageResponse updateUser(
            @RequestParam String userId,
            @Valid @RequestBody UserUpdateRequest request) {

        User user = userService.updateUser(userId, request);

        String message = "Updated user with userId " + user.getUserId();

        return new MessageResponse(message);
    }
    
    @GetMapping("/me")
    public UserProfileResponse getUser(
            @RequestParam String userId) {

        return userService.getUserProfile(userId);
    }
    
    @PostMapping("/email")
    public EmailResponse getUserByEmail(
            @Valid @RequestBody EmailRequest request) {

        User user = userService.getUserByEmail(request.getEmail());

        return new EmailResponse(user.getEmail(), user.getUserId());
    }
}