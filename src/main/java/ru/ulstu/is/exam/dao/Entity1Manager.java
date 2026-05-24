package ru.ulstu.is.exam.dao;

import ru.ulstu.is.exam.entity.Entity1;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface Entity1Manager {

    Page<Entity1> findAll(String search, int page, int size, String sortField);

    Entity1 findById(UUID id);

    Entity1 save(Entity1 entity1);

    void delete(UUID id);
}