package ru.ulstu.is.exam.dto.entity2;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class Entity2CreateRequest {

    @NotBlank(message = "Название обязательно")
    private String title;

    @NotNull(message = "Значение обязательно")
    @Min(value = 1, message = "Минимальное значение — 1")
    @Max(value = 100000, message = "Слишком большое значение")
    private Integer valueField;

    @NotNull(message = "Необходимо выбрать Entity1")
    private UUID entity1Id;
}