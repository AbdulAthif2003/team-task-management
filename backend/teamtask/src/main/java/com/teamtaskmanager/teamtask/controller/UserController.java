package com.teamtaskmanager.teamtask.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.teamtaskmanager.teamtask.entity.User;
import com.teamtaskmanager.teamtask.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Public Registration
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.createUser(user);
    }

    // Forgot Password
    @PutMapping("/forgot-password")
    public String forgotPassword(
            @RequestParam String username,
            @RequestParam String newPassword) {

        userService.resetPassword(username, newPassword);
        return "Password updated successfully";
    }
}
