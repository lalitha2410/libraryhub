package com.libraryhub.service;

import com.libraryhub.dto.request.AuthRequest;
import com.libraryhub.dto.response.ApiResponse;
import com.libraryhub.entity.User;
import com.libraryhub.exception.BadRequestException;
import com.libraryhub.repository.UserRepository;
import com.libraryhub.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;
    private final UserDetailsService uds;

    public ApiResponse.MessageResponse register(AuthRequest.Register req) {
        if (userRepository.existsByUsername(req.getUsername())) throw new BadRequestException("Username taken");
        if (userRepository.existsByEmail(req.getEmail())) throw new BadRequestException("Email already registered");
        User.Role role = User.Role.LIBRARIAN;
        if (req.getRole() != null && req.getRole().equalsIgnoreCase("ADMIN")) role = User.Role.ADMIN;
        userRepository.save(User.builder().username(req.getUsername()).email(req.getEmail())
                .password(encoder.encode(req.getPassword())).role(role).build());
        return new ApiResponse.MessageResponse("Registration successful", true);
    }

    public ApiResponse.Auth login(AuthRequest.Login req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
        UserDetails ud = uds.loadUserByUsername(req.getUsername());
        User user = userRepository.findByUsername(req.getUsername()).orElseThrow();
        return ApiResponse.Auth.builder().token(jwtUtil.generate(ud))
                .username(user.getUsername()).role(user.getRole().name()).build();
    }
}
