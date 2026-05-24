package ru.ulstu.is.exam.service;

import org.springframework.data.domain.Page;
import ru.ulstu.is.exam.dto.entity1.Entity1CreateRequest;
import ru.ulstu.is.exam.dto.entity1.Entity1UpdateRequest;
import ru.ulstu.is.exam.dto.entity1.Entity1Response;

import java.util.UUID;

public interface Entity1Service {

    Page<Entity1Response> findAll(String search, int page, int size, String sortField);

    Entity1Response findById(UUID id);

    Entity1Response create(Entity1CreateRequest request);

    Entity1Response update(UUID id, Entity1UpdateRequest request);

    void delete(UUID id);
}