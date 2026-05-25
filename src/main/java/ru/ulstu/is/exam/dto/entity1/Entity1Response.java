package ru.ulstu.is.exam.dto.entity1;

import lombok.Data;

import java.util.Set;
import java.util.UUID;

@Data
public class Entity1Response {

    private UUID id;

    private String name;

    private String description;

    private Set<UUID> entity3Ids;

    private String imageBase64;
}