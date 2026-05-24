package ru.ulstu.is.exam.dto.entity1;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;
import java.util.UUID;

@Data
public class Entity1CreateRequest {

    @NotBlank
    @Size(min = 2, max = 255)
    private String name;

    private String description;

    private Set<UUID> entity3Ids;
}