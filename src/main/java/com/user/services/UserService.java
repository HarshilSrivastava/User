package com.user.services;

import com.user.entities.User;

import java.util.List;

public interface UserService {

    // Save User
    public User saveUser(User user);

    // Get User
    public User getUser(String userId);

    // Get List Of User
    public List<User> getAllUsers();


}
