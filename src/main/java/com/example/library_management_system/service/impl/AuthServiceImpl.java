package com.example.library_management_system.service.impl;

import com.example.library_management_system.Exception.UserException;
import com.example.library_management_system.configurations.CustomUserServiceImpl;
import com.example.library_management_system.configurations.JwtUtils;
import com.example.library_management_system.domain.UserRole;
import com.example.library_management_system.mapper.UserMapper;
import com.example.library_management_system.model.PasswordResetToken;
import com.example.library_management_system.model.User;
import com.example.library_management_system.payload.dto.UserDTO;
import com.example.library_management_system.payload.response.AuthResponse;
import com.example.library_management_system.repository.PasswordResetTokenRepository;
import com.example.library_management_system.repository.UserRepository;
import com.example.library_management_system.service.AuthService;
import com.example.library_management_system.service.EmailService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final UserMapper userMapper;
    private final CustomUserServiceImpl customUserServiceImpl;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final EmailService emailService;

    @Override
    public AuthResponse login(String email, String password) {

        Authentication auth = authenticate(email, password);

        SecurityContextHolder.getContext().setAuthentication(auth);
//        Collection<?extends GrantedAuthority> authorities = auth.getAuthorities();
//        String role = authorities.iterator().next().getAuthority();
        String token = jwtUtils.generateToken(auth);

        User user = userRepository.findByEmail(email);

        user.setLastlogin(LocalDateTime.now());
        userRepository.save(user);

        AuthResponse response = new AuthResponse();
        response.setTitle("Login Success");
        response.setMessage("Welcome back "+user.getFullName());
        response.setJwt(token);
        response.setUser(userMapper.toDTO(user));

        return response;
    }
    private Authentication authenticate(String username, String password) throws UserException{
        UserDetails userDetails = customUserServiceImpl.loadUserByUsername(username);

        if(userDetails == null){
            throw new UserException("User Not found!");
        }

        if(!passwordEncoder.matches(password, userDetails.getPassword())){
            throw new UserException("Invalid Password!");
        }
        return new UsernamePasswordAuthenticationToken(username,
                null,
                userDetails.getAuthorities());
    }

    @Override
    public AuthResponse signUp(UserDTO request) throws UserException{
       User user = userRepository.findByEmail(request.getEmail());

       if(user != null){
           throw new UserException("Email already exists");
       }

       User createdUser = new User();
       createdUser.setEmail(request.getEmail());
       createdUser.setPhone(request.getPhone());
       createdUser.setFullName(request.getFullName());
       createdUser.setLastlogin(LocalDateTime.now());
       createdUser.setRole(UserRole.ROLE_USER);
       createdUser.setPassword(passwordEncoder.encode(request.getPassword()));

       User savedUser = userRepository.save(createdUser);

        Authentication auth = authenticate(request.getEmail(), request.getPassword());

        SecurityContextHolder.getContext().setAuthentication(auth);

        String jwt = jwtUtils.generateToken(auth);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setTitle("Welcome "+createdUser.getFullName());
        authResponse.setMessage("Register success");
        authResponse.setUser(userMapper.toDTO(savedUser));

        return authResponse;
    }

    @Transactional
    public void createPasswordResetToken(String email) throws UserException {

        String frontEndUrl = "http://localhost:5173";

        User user = userRepository.findByEmail(email);
        if(user == null){
            throw new UserException("User not found with email: "+email);
        }

        String token = UUID.randomUUID().toString();

        PasswordResetToken passwordResetToken = PasswordResetToken
                .builder()
                .token(token)
                .user(user)
                .expirationDate(LocalDateTime.now().plusMinutes(15))
                .build();

        passwordResetTokenRepository.save(passwordResetToken);
        String resetLink = frontEndUrl + token;
        String subject = "Password Reset Request";
        String body = "Dear " + user.getFullName() + ",\n\n" +
                "We received a request to reset your password. Please click the link below to reset your password:\n\n" +
                resetLink + "\n\n" + "the link will be valid for only 15 minutes.\n\n" +
                "If you did not request a password reset, please ignore this email.\n\n" +
                "Best regards,\n" +
                "Library Management System Team";
        emailService.sendEmail(user.getEmail(), subject, body);

    }

    @Transactional
    public void resetPassword(String token, String newPassword) {
        PasswordResetToken passwordResetToken =
                passwordResetTokenRepository.findByToken(token)
                        .orElseThrow(
                                () -> new UserException("Invalid password reset token")
                        );

        if (passwordResetToken.isExpired()) {
            passwordResetTokenRepository.delete(passwordResetToken);
            throw new UserException("Password reset token has expired");
        }

        User passwordChangedUser =
                userRepository.findByEmail(passwordResetToken.getUser().getEmail());
        passwordChangedUser.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(passwordChangedUser);
        passwordResetTokenRepository.delete(passwordResetToken);
    }

}
