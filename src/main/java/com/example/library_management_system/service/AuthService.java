package com.example.library_management_system.service;

import com.example.library_management_system.Exception.UserException;
import com.example.library_management_system.payload.dto.UserDTO;
import com.example.library_management_system.payload.response.AuthResponse;

public interface AuthService {

    AuthResponse login(String username, String password);

    AuthResponse signUp(UserDTO request) throws UserException;

    void createPasswordResetToken(String email);

    void resetPassword(String token, String newPassword);

}
