package com.vet.pet_manager.controller;

import com.vet.pet_manager.model.Appointment;
import com.vet.pet_manager.model.dto.AppointmentDTO;
import com.vet.pet_manager.service.AppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/appointments")
public class AppointmentController {
    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService){
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public List<AppointmentDTO> getAppointments(@RequestParam(required = false) Long doctorId) {
        if (doctorId != null) {
            return appointmentService.getAllAppointmentsByDoctorDto(doctorId);
        }
        return appointmentService.getAllAppointmentsDto();
    }

    /*
        POST to create a new appointment
    */
    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment){
        Appointment saved = appointmentService.createAppointment(appointment);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /*
        DELETE to delete an appointment
    */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id){
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }
}
