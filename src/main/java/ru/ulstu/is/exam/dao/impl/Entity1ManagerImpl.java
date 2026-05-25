package ru.ulstu.is.exam.dao.impl;

import lombok.RequiredArgsConstructor;
import ru.ulstu.is.exam.entity.Entity1;
import ru.ulstu.is.exam.dao.Entity1Manager;
import ru.ulstu.is.exam.exception.NotFoundException;
import ru.ulstu.is.exam.repository.Entity1Repository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class Entity1ManagerImpl implements Entity1Manager {

    private final Entity1Repository repository;

    @Override
    public Page<Entity1> findAll(String search, int page, int size, String sortField) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortField));

        if (search == null || search.isBlank()) {
            return repository.findAll(pageable);
        }

        return repository.findByNameContainingIgnoreCase(search, pageable);
    }

    @Override
    public Entity1 findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Entity1 не найдена"));
    }

    @Override
    public Entity1 save(Entity1 entity1) {
        return repository.save(entity1);
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }
}