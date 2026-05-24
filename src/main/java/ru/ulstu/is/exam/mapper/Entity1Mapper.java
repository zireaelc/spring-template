package ru.ulstu.is.exam.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.ulstu.is.exam.dto.entity1.Entity1CreateRequest;
import ru.ulstu.is.exam.dto.entity1.Entity1Response;
import ru.ulstu.is.exam.entity.Entity1;

@Mapper(componentModel = "spring")
public interface Entity1Mapper {

    Entity1 toEntity(Entity1CreateRequest request);

    @Mapping(
            target = "entity3Ids",
            expression = "java(entity.getEntity3List()" +
                    ".stream()" +
                    ".map(e -> e.getId())" +
                    ".collect(java.util.stream.Collectors.toSet()))"
    )
    Entity1Response toResponse(Entity1 entity);
}