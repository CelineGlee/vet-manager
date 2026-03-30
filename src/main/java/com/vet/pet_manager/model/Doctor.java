package com.vet.pet_manager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "doctor name must not be empty")
    private String firstName;
    private String lastName;

    public Long getId(){
        return this.id;
    }
    public String getLastName() {
        return this.lastName;
    }

    public String getFirstName() {
        return this.firstName;
    }
}
