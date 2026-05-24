package ru.ulstu.is.exam.repository;

import ru.ulstu.is.exam.entity.Entity3;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface Entity3Repository extends JpaRepository<Entity3, UUID> {
    List<Entity3> findByTitleContainingIgnoreCase(String title);
}