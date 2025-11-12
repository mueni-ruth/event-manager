package com.eventmanager.service;

import com.eventmanager.dto.UserDto;
import com.eventmanager.entity.User;

import java.util.List;

public interface UserService {
    UserDto createUser(User user);
    List<UserDto> getAllUsers();
    UserDto getUserById(Long id);
    UserDto updateUser(Long id, User userDetails);
    void deleteUser(Long id);
    UserDto getCurrentUser();
}