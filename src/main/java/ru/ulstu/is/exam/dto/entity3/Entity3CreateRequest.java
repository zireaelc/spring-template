package ru.ulstu.is.exam.dto.entity3;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Entity3CreateRequest {

    @NotBlank
    private String title;
}