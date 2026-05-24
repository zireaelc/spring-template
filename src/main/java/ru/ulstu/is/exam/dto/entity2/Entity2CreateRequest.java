package ru.ulstu.is.exam.dto.entity2;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class Entity2CreateRequest {

    @NotBlank
    private String title;

    @NotNull
    private Integer valueField;

    @NotNull
    private UUID entity1Id;
}