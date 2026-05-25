package ru.ulstu.is.exam.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Неверный формат почты")
    private String email;

    @NotBlank
    private String password;
}