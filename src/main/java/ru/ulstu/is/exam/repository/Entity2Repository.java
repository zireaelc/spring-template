package ru.ulstu.is.exam.repository;

import ru.ulstu.is.exam.entity.Entity2;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface Entity2Repository extends JpaRepository<Entity2, UUID> {
    List<Entity2> findByTitleContainingIgnoreCase(String title);
}