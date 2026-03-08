package com.example.practicsejava.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
    @NotBlank(message = "USERNAME_CAN_NOT_BE_EMPTY")
    private String username;
    @NotBlank(message = "PASSWORD_CAN_NOT_BE_EMPTY")
    private String password;
}
