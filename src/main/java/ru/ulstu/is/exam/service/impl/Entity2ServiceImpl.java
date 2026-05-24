package ru.ulstu.is.exam.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.ulstu.is.exam.dao.Entity1Manager;
import ru.ulstu.is.exam.dao.Entity2Manager;
import ru.ulstu.is.exam.dto.entity2.Entity2CreateRequest;
import ru.ulstu.is.exam.dto.entity2.Entity2UpdateRequest;
import ru.ulstu.is.exam.dto.entity2.Entity2Response;
import ru.ulstu.is.exam.entity.Entity2;
import ru.ulstu.is.exam.mapper.Entity2Mapper;
import ru.ulstu.is.exam.service.Entity2Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class Entity2ServiceImpl implements Entity2Service {

    private final Entity2Manager manager;
    private final Entity1Manager entity1Manager;
    private final Entity2Mapper mapper;

    @Override
    public List<Entity2Response> findAll(String search) {

        return manager.findAll(search)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public Entity2Response findById(UUID id) {

        return mapper.toResponse(
                manager.findById(id)
        );
    }

    @Override
    public Entity2Response create(Entity2CreateRequest request) {

        Entity2 entity = mapper.toEntity(request);

        entity.setEntity1(
                entity1Manager.findById(
                        request.getEntity1Id()
                )
        );

        return mapper.toResponse(
                manager.save(entity)
        );
    }

    @Override
    public Entity2Response update(
            UUID id,
            Entity2UpdateRequest request
    ) {

        Entity2 entity = manager.findById(id);

        entity.setTitle(request.getTitle());
        entity.setValueField(request.getValueField());

        entity.setEntity1(
                entity1Manager.findById(
                        request.getEntity1Id()
                )
        );

        return mapper.toResponse(
                manager.save(entity)
        );
    }

    @Override
    public void delete(UUID id) {
        manager.delete(id);
    }
}