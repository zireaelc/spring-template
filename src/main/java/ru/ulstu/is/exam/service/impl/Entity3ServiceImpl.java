package ru.ulstu.is.exam.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.ulstu.is.exam.dao.Entity3Manager;
import ru.ulstu.is.exam.dto.entity3.Entity3CreateRequest;
import ru.ulstu.is.exam.dto.entity3.Entity3UpdateRequest;
import ru.ulstu.is.exam.dto.entity3.Entity3Response;
import ru.ulstu.is.exam.entity.Entity3;
import ru.ulstu.is.exam.mapper.Entity3Mapper;
import ru.ulstu.is.exam.service.Entity3Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class Entity3ServiceImpl implements Entity3Service {

    private final Entity3Manager manager;
    private final Entity3Mapper mapper;

    @Override
    public List<Entity3Response> findAll(String search) {

        return manager.findAll(search)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public Entity3Response findById(UUID id) {

        return mapper.toResponse(
                manager.findById(id)
        );
    }

    @Override
    public Entity3Response create(Entity3CreateRequest request) {

        Entity3 entity = mapper.toEntity(request);

        return mapper.toResponse(
                manager.save(entity)
        );
    }

    @Override
    public Entity3Response update(
            UUID id,
            Entity3UpdateRequest request
    ) {

        Entity3 entity = manager.findById(id);

        entity.setTitle(request.getTitle());

        return mapper.toResponse(
                manager.save(entity)
        );
    }

    @Override
    public void delete(UUID id) {
        manager.delete(id);
    }
}