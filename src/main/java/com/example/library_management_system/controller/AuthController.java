package com.example.library_management_system.controller;

import com.example.library_management_system.Exception.UserException;
import com.example.library_management_system.payload.dto.UserDTO;
import com.example.library_management_system.payload.request.ForgotPasswordRequest;
import com.example.library_management_system.payload.request.LoginRequest;
import com.example.library_management_system.payload.request.ResetPasswordRequest;
import com.example.library_management_system.payload.response.AuthResponse;
import com.example.library_management_system.service.impl.AuthServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthServiceImpl authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signUpHandler(
            @Valid @RequestBody UserDTO dto
            ) throws UserException {

        AuthResponse res = authService.signUp(dto);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginHandler(
            @Valid @RequestBody LoginRequest request
    ) throws UserException {

        AuthResponse res = authService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(res);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<AuthResponse> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequest request
    ) throws UserException {
        authService.createPasswordResetToken(request.getEmail());
        AuthResponse res = new AuthResponse();
        res.setTitle("Password Reset Email Sent");
        res.setMessage("Please check your email for password reset instructions.");
        return ResponseEntity.ok(res);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<AuthResponse> resetPassword(
            @Valid @RequestBody ResetPasswordRequest request
    ) throws UserException {
        authService.resetPassword(request.getToken(), request.getNewPassword());
        AuthResponse res = new AuthResponse();
        res.setTitle("Password Reset Successful");
        res.setMessage("Your password has been successfully reset.");
        return ResponseEntity.ok(res);
    }

}
