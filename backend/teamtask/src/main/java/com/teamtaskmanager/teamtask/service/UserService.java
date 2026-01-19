package com.teamtaskmanager.teamtask.service;

import com.teamtaskmanager.teamtask.entity.User;

public interface UserService {
    User createUser(User user);
    void resetPassword(String username, String newPassword);
}
