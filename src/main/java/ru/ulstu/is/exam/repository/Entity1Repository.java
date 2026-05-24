package ru.ulstu.is.exam.repository;

import ru.ulstu.is.exam.entity.Entity1;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface Entity1Repository extends JpaRepository<Entity1, UUID> {

    Page<Entity1> findByNameContainingIgnoreCase(String name, Pageable pageable);
}