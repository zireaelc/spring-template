package ru.ulstu.is.exam.dao;

import ru.ulstu.is.exam.entity.Entity2;

import java.util.List;
import java.util.UUID;

public interface Entity2Manager {

    List<Entity2> findAll(String search);

    Entity2 findById(UUID id);

    Entity2 save(Entity2 entity2);

    void delete(UUID id);
}