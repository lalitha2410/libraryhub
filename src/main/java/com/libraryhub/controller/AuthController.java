package com.libraryhub.controller;

import com.libraryhub.dto.request.AuthRequest;
import com.libraryhub.dto.response.ApiResponse;
import com.libraryhub.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/auth") @RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register") public ResponseEntity<ApiResponse.MessageResponse> register(@Valid @RequestBody AuthRequest.Register r) { return ResponseEntity.ok(authService.register(r)); }
    @PostMapping("/login") public ResponseEntity<ApiResponse.Auth> login(@Valid @RequestBody AuthRequest.Login r) { return ResponseEntity.ok(authService.login(r)); }
}
