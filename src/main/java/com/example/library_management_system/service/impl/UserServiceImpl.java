package com.example.library_management_system.service.impl;

import com.example.library_management_system.mapper.UserMapper;
import com.example.library_management_system.model.User;
import com.example.library_management_system.payload.dto.UserDTO;
import com.example.library_management_system.repository.UserRepository;
import com.example.library_management_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDTO getCurrentUser() throws Exception {
        String userEmail = SecurityContextHolder.getContext().getAuthentication()
                .getName();
        User user = userRepository.findByEmail(userEmail);
        if(user==null){
            throw new Exception("User not found with email: " + userEmail);
        }
        return userMapper.toDTO(user);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toDTO)
                .toList();
    }
}
