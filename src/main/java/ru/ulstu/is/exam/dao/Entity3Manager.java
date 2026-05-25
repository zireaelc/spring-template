package ru.ulstu.is.exam.dao;

import ru.ulstu.is.exam.entity.Entity3;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface Entity3Manager {

    List<Entity3> findAll(String search);

    List<Entity3> findAllById(Set<UUID> ids);

    Entity3 findById(UUID id);

    Entity3 save(Entity3 entity3);

    void delete(UUID id);
}