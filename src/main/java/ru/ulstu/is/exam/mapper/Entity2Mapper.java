package ru.ulstu.is.exam.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.ulstu.is.exam.dto.entity2.Entity2CreateRequest;
import ru.ulstu.is.exam.dto.entity2.Entity2Response;
import ru.ulstu.is.exam.entity.Entity2;

@Mapper(componentModel = "spring")
public interface Entity2Mapper {

    Entity2 toEntity(Entity2CreateRequest request);

    @Mapping(target = "entity1Id", source = "entity1.id")
    @Mapping(target = "entity1Name", source = "entity1.name")
    Entity2Response toResponse(Entity2 entity);
}