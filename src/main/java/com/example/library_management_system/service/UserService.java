package com.example.library_management_system.service;

import com.example.library_management_system.payload.dto.UserDTO;

import java.util.List;

public interface UserService {

    public UserDTO getCurrentUser() throws Exception;

    public List<UserDTO> getAllUsers();

}
