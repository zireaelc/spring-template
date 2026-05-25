package ru.ulstu.is.exam.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.ulstu.is.exam.dto.entity1.Entity1CreateRequest;
import ru.ulstu.is.exam.dto.entity1.Entity1Response;
import ru.ulstu.is.exam.entity.Entity1;

import java.util.Base64;
import java.util.Collections;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface Entity1Mapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "image", ignore = true)
    @Mapping(target = "entity3List", ignore = true)
    Entity1 toEntity(Entity1CreateRequest request);

    @Mapping(
            target = "imageBase64",
            expression = "java(toBase64(entity.getImage()))"
    )
    @Mapping(
            target = "entity3Ids",
            expression = "java(entity.getEntity3List() == null " +
                    "? java.util.Collections.emptySet() " +
                    ": entity.getEntity3List()" +
                    ".stream()" +
                    ".map(e -> e.getId())" +
                    ".collect(java.util.stream.Collectors.toSet()))"
    )
    Entity1Response toResponse(Entity1 entity);

    default String toBase64(byte[] image) {

        if (image == null || image.length == 0) {
            return null;
        }

        return Base64.getEncoder()
                .encodeToString(image);
    }
}