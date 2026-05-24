package ru.ulstu.is.exam.dto.entity3;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Entity3UpdateRequest {

    @NotBlank
    private String title;
}