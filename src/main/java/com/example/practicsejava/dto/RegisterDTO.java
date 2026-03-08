package com.example.practicsejava.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterDTO {
    @NotBlank(message = "USERNAME_CAN_NOT_BE_EMPTY")
    private String username;
    @NotBlank(message = "EMAIL_CAN_NOT_BE_EMPTY")
    @Email(message = "EMAIL_MUST_BE_VALID")
    private String email;
    @NotBlank(message = "PASSWORD_CAN_NOT_BE_EMPTY")
    @Size(min = 6, message = "PASSWORD_MUST_BE_AT_LEAST_6_CHARACTERS")
    private String password;
}
