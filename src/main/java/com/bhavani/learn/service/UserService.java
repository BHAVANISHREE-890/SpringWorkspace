package com.bhavani.learn.service;

import java.util.List;

import com.bhavani.learn.model.User;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    User updateUserById(Long id,User user);
    void deleteUserById(Long id);
}

