package com.example.library_management_system.payload.dto;

import com.example.library_management_system.domain.UserRole;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {

    private Long id;

    @NotNull(message = "Email cannot be empty")
    private String email;

    @NotNull(message = "Full name cannot be empty")
    private String fullName;

    private UserRole role;

    @NotNull(message = "Password cannot be empty")
    private String password;

    private String phone;

    private String username;

    private LocalDateTime lastLogin;
}
