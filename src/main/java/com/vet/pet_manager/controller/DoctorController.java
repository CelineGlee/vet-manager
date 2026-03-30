package com.vet.pet_manager.controller;

import com.vet.pet_manager.model.Doctor;
import com.vet.pet_manager.model.dto.DoctorDTO;
import com.vet.pet_manager.service.DoctorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("api/doctors")
public class DoctorController {
    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService){
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<DoctorDTO> getAllDoctors(){
        return doctorService.getAllDoctorsDto();
    }

    @PostMapping
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor){
        return ResponseEntity.ok(doctorService.saveDoctor(doctor));
    }
}
