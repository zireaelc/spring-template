package ru.ulstu.is.exam.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import ru.ulstu.is.exam.dao.Entity1Manager;
import ru.ulstu.is.exam.dao.Entity3Manager;
import ru.ulstu.is.exam.dto.entity1.Entity1CreateRequest;
import ru.ulstu.is.exam.dto.entity1.Entity1UpdateRequest;
import ru.ulstu.is.exam.dto.entity1.Entity1Response;
import ru.ulstu.is.exam.entity.Entity1;
import ru.ulstu.is.exam.entity.Entity3;
import ru.ulstu.is.exam.mapper.Entity1Mapper;
import ru.ulstu.is.exam.service.Entity1Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class Entity1ServiceImpl implements Entity1Service {

    private final Entity1Manager manager;
    private final Entity3Manager entity3Manager;
    private final Entity1Mapper mapper;

    @Override
    public Page<Entity1Response> findAll(String search, int page, int size, String sortField) {

        return manager
                .findAll(search, page, size, sortField)
                .map(mapper::toResponse);
    }

    @Override
    public Entity1Response findById(UUID id) {

        return mapper.toResponse(
                manager.findById(id)
        );
    }

    @Override
    public Entity1Response create(Entity1CreateRequest request) {

        Entity1 entity = mapper.toEntity(request);

        if (request.getEntity3Ids() != null) {

            Set<Entity3> entity3List = new HashSet<>();

            for (UUID entity3Id : request.getEntity3Ids()) {
                entity3List.add(
                        entity3Manager.findById(entity3Id)
                );
            }

            entity.setEntity3List(entity3List);
        }

        return mapper.toResponse(manager.save(entity));
    }

    @Override
    public Entity1Response update(UUID id, Entity1UpdateRequest request) {

        Entity1 entity = manager.findById(id);

        entity.setName(request.getName());
        entity.setDescription(request.getDescription());

        Set<Entity3> entity3List = new HashSet<>();

        if (request.getEntity3Ids() != null) {

            for (UUID entity3Id : request.getEntity3Ids()) {

                entity3List.add(
                        entity3Manager.findById(entity3Id)
                );
            }
        }

        entity.setEntity3List(entity3List);

        return mapper.toResponse(
                manager.save(entity)
        );
    }

    @Override
    public void delete(UUID id) {
        manager.delete(id);
    }
}