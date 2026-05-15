package com.workforge.service;

import com.workforge.dto.request.UserRequest;
import com.workforge.entity.Role;
import com.workforge.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest request);
    UserResponse getUserById(Long id);
    UserResponse getUserByEmail(String email);
    List<UserResponse> getAllUsers();
    List<UserResponse> getUsersByRole(Role role);
    List<UserResponse> searchUsersByEmail(String email);
    UserResponse updateUser(Long id, UserRequest request);
    void changePassword(String email, String oldPassword, String newPassword);
    UserResponse updateUserRole(Long id, Role role);
    void deleteUser(Long id);
}
