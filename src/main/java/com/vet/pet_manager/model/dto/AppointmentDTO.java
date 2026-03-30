package com.vet.pet_manager.model.dto;

import java.time.LocalDateTime;
public record AppointmentDTO (
    Long id,
    LocalDateTime appointTime,
    String petName,
    String doctorName,
    String status
){}
