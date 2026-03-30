package com.vet.pet_manager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "pet name must not be empty")
    private String name;
    private String type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private Owner owner;

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public Long getId() {
        return this.id;
    }
}
