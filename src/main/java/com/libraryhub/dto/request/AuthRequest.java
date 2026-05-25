package com.libraryhub.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

public class AuthRequest {
    @Data public static class Register {
        @NotBlank private String username;
        @NotBlank @Email private String email;
        @NotBlank @Size(min=6) private String password;
        private String role;
    }
    @Data public static class Login {
        @NotBlank private String username;
        @NotBlank private String password;
    }
}
