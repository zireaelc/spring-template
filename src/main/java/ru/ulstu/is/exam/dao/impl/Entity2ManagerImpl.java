package ru.ulstu.is.exam.dao.impl;

import lombok.RequiredArgsConstructor;
import ru.ulstu.is.exam.entity.Entity2;
import ru.ulstu.is.exam.dao.Entity2Manager;
import ru.ulstu.is.exam.exception.NotFoundException;
import ru.ulstu.is.exam.repository.Entity2Repository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class Entity2ManagerImpl implements Entity2Manager {

    private final Entity2Repository repository;

    @Override
    public List<Entity2> findAll(String search) {

        if (search == null || search.isBlank()) {
            return repository.findAll();
        }

        return repository.findByTitleContainingIgnoreCase(search);
    }

    @Override
    public Entity2 findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Entity2 не найдена"));
    }

    @Override
    public Entity2 save(Entity2 entity2) {
        return repository.save(entity2);
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }
}