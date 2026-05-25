package com.libraryhub.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MemberRequest {
    @NotBlank private String memberId;
    @NotBlank private String fullName;
    @NotBlank @Email private String email;
    private String phone;
    private String address;
}
