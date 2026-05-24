package ru.ulstu.is.exam.service;

import ru.ulstu.is.exam.dto.entity2.Entity2CreateRequest;
import ru.ulstu.is.exam.dto.entity2.Entity2UpdateRequest;
import ru.ulstu.is.exam.dto.entity2.Entity2Response;

import java.util.List;
import java.util.UUID;

public interface Entity2Service {

    List<Entity2Response> findAll(String search);

    Entity2Response findById(UUID id);

    Entity2Response create(Entity2CreateRequest request);

    Entity2Response update(
            UUID id,
            Entity2UpdateRequest request
    );

    void delete(UUID id);
}