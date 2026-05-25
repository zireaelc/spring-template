package ru.ulstu.is.exam.dto.entity1;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.Set;
import java.util.UUID;

@Data
public class Entity1UpdateRequest {

    @NotBlank(message = "Название обязательно")
    @Size(
            min = 2,
            max = 255,
            message = "Название должно содержать от 2 до 255 символов"
    )
    private String name;

    @Size(
            max = 1000,
            message = "Описание не должно превышать 1000 символов"
    )
    private String description;

    @NotEmpty(message = "Выберите хотя бы одну Entity3")
    private Set<UUID> entity3Ids;

    private MultipartFile image;
}