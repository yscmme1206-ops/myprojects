package com.interviewdemo.userservice.controller;

import com.interviewdemo.userservice.response.UserResponse;
import com.interviewdemo.userservice.service.UserService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    private ResponseEntity<List<UserResponse>> getUserDetails() {
        List<UserResponse> usersList = userService.getAllUserDetails();
        return ResponseEntity.status(HttpStatus.OK).body(usersList);
    }

}