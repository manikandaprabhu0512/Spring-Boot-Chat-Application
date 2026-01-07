package com.manikanda.auth_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is Required")
    @Email(message = "Email Should be valid")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

}
