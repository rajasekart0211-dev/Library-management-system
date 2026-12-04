package com.example.library_management_system.mapper;

import com.example.library_management_system.model.User;
import com.example.library_management_system.payload.dto.UserDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserMapper {

    public UserDTO toDTO(User user){
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setEmail(user.getEmail());
        userDTO.setFullName(user.getFullName());
        userDTO.setPhone(user.getPhone());
        userDTO.setLastLogin(user.getLastlogin());
        userDTO.setRole(user.getRole());

        return userDTO;
    }

    public User toEntity(UserDTO dto){
        return User.builder()
                .email(dto.getEmail())
                .password(dto.getEmail())
                .createdAt(LocalDateTime.now())
                .phone(dto.getPhone())
                .fullName(dto.getFullName())
                .role(dto.getRole())
                .build();
    }

    public List<UserDTO> toDTOList(List<User> users){
        return users.stream()
                .map(this::toDTO)
                .toList();
    }

    public Set<UserDTO> toDTOSet(Set<User> users){
        return users.stream()
                .map(this::toDTO)
                .collect(Collectors.toSet());
    }


}
