package ru.ulstu.is.exam.dto.entity2;

import lombok.Data;

import java.util.UUID;

@Data
public class Entity2Response {

    private UUID id;

    private String title;

    private Integer valueField;

    private UUID entity1Id;

    private String entity1Name;
}