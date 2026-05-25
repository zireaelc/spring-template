package ru.ulstu.is.exam.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "entity1")
public class Entity1 {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    @Size(min = 2, max = 255)
    private String name;

    @Column(length = 1000)
    private String description;

    @OneToMany(mappedBy = "entity1", cascade = CascadeType.ALL)
    private Set<Entity2> entity2List = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "entity1_entity3",
            joinColumns = @JoinColumn(name = "entity1_id"),
            inverseJoinColumns = @JoinColumn(name = "entity3_id")
    )
    private List<Entity3> entity3List = new LinkedList<>();

    @Lob
    @Column(name = "image")
    private byte[] image;
}