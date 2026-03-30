package com.vet.pet_manager.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime appointTime;
    private String status;

    // Relationship
    @ManyToOne(fetch = FetchType.LAZY)
    private Pet pet;

    @ManyToOne(fetch = FetchType.LAZY)
    private Doctor doctor;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus appointmentStatus;

    public Long getId(){
        return this.id;
    }

    public LocalDateTime getAppointTime(){
        return this.appointTime;
    }

    public String getStatus(){
        return this.status;
    }

    public Pet getPet(){
        return this.pet;
    }

    public Doctor getDoctor(){
        return this.doctor;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }
}



