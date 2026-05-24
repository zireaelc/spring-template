package ru.ulstu.is.exam.service;

import ru.ulstu.is.exam.dto.entity3.Entity3CreateRequest;
import ru.ulstu.is.exam.dto.entity3.Entity3UpdateRequest;
import ru.ulstu.is.exam.dto.entity3.Entity3Response;

import java.util.List;
import java.util.UUID;

public interface Entity3Service {

    List<Entity3Response> findAll(String search);

    Entity3Response findById(UUID id);

    Entity3Response create(Entity3CreateRequest request);

    Entity3Response update(
            UUID id,
            Entity3UpdateRequest request
    );

    void delete(UUID id);
}