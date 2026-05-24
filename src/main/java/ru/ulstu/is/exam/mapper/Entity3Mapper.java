package ru.ulstu.is.exam.mapper;

import org.mapstruct.Mapper;
import ru.ulstu.is.exam.dto.entity3.Entity3CreateRequest;
import ru.ulstu.is.exam.dto.entity3.Entity3Response;
import ru.ulstu.is.exam.entity.Entity3;

@Mapper(componentModel = "spring")
public interface Entity3Mapper {

    Entity3 toEntity(Entity3CreateRequest request);

    Entity3Response toResponse(Entity3 entity);
}