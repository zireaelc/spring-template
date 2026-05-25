package ru.ulstu.is.exam.dao.impl;

import lombok.RequiredArgsConstructor;
import ru.ulstu.is.exam.entity.Entity3;
import ru.ulstu.is.exam.dao.Entity3Manager;
import ru.ulstu.is.exam.exception.NotFoundException;
import ru.ulstu.is.exam.repository.Entity3Repository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class Entity3ManagerImpl implements Entity3Manager {

    private final Entity3Repository repository;

    @Override
    public List<Entity3> findAll(String search) {

        if (search == null || search.isBlank()) {
            return repository.findAll();
        }

        return repository.findByTitleContainingIgnoreCase(search);
    }

    @Override
    public List<Entity3> findAllById(Set<UUID> ids) {

        return repository.findAllById(ids);
    }

    @Override
    public Entity3 findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Entity3 не найдена"));
    }

    @Override
    public Entity3 save(Entity3 entity3) {
        return repository.save(entity3);
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }
}