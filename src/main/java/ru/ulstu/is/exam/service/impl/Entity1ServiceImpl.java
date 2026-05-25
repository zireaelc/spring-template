package ru.ulstu.is.exam.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.ulstu.is.exam.dao.Entity1Manager;
import ru.ulstu.is.exam.dao.Entity3Manager;
import ru.ulstu.is.exam.dto.entity1.Entity1CreateRequest;
import ru.ulstu.is.exam.dto.entity1.Entity1UpdateRequest;
import ru.ulstu.is.exam.dto.entity1.Entity1Response;
import ru.ulstu.is.exam.entity.Entity1;
import ru.ulstu.is.exam.entity.Entity3;
import ru.ulstu.is.exam.mapper.Entity1Mapper;
import ru.ulstu.is.exam.service.Entity1Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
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

        Entity1 entity = new Entity1();

        entity.setName(request.getName());
        entity.setDescription(request.getDescription());

        entity.setEntity3List(
                new ArrayList<>(
                        entity3Manager.findAllById(
                                request.getEntity3Ids()
                        )
                )
        );

        try {

            if (request.getImage() != null
                    && !request.getImage().isEmpty()) {

                validateImage(request.getImage());
                entity.setImage(
                        request.getImage().getBytes()
                );
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return mapper.toResponse(
                manager.save(entity)
        );
    }

    @Override
    public Entity1Response update(
            UUID id,
            Entity1UpdateRequest request
    ) {

        Entity1 entity =
                manager.findById(id);

        entity.setName(request.getName());
        entity.setDescription(request.getDescription());

        entity.setEntity3List(
                new ArrayList<>(
                        entity3Manager.findAllById(
                                request.getEntity3Ids()
                        )
                )
        );

        try {

            if (request.getImage() != null
                    && !request.getImage().isEmpty()) {

                validateImage(request.getImage());
                entity.setImage(
                        request.getImage().getBytes()
                );
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return mapper.toResponse(
                manager.save(entity)
        );
    }

    @Override
    public void delete(UUID id) {
        manager.delete(id);
    }

    private void validateImage(MultipartFile image) {

        if (image == null || image.isEmpty()) {
            return;
        }

        String contentType = image.getContentType();

        if (contentType == null ||
                (!contentType.equals("image/jpeg")
                        && !contentType.equals("image/png"))) {

            throw new IllegalArgumentException(
                    "Допустимы только PNG и JPEG"
            );
        }

        long maxSize = 5 * 1024 * 1024;

        if (image.getSize() > maxSize) {

            throw new IllegalArgumentException(
                    "Максимальный размер изображения — 5MB"
            );
        }
    }
}