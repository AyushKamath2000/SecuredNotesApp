package com.newsecurity.security.Services;

import com.newsecurity.security.dtos.UserDTO;
import com.newsecurity.security.models.User;

import java.util.List;

public interface userService {
    void updateUserRole(Long userId, String roleName);

    List<User> getAllUsers();

    UserDTO getUserById(Long id);



}
