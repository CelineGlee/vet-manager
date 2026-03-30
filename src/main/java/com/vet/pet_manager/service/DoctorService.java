package com.vet.pet_manager.service;

import com.vet.pet_manager.model.Appointment;
import com.vet.pet_manager.model.Doctor;
import com.vet.pet_manager.model.dto.DoctorDTO;
import com.vet.pet_manager.repository.DoctorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public DoctorDTO convertToDto (Doctor doctor) {
        return new DoctorDTO(
                doctor.getFirstName(),
                doctor.getLastName()
        );
    }

    // get all doctors
    public List<DoctorDTO> getAllDoctorsDto() {
        return doctorRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // get one doctor by id
    public Doctor getDoctor(Long doctorId) {
        return doctorRepository.findDoctorById(doctorId);
    }

    // create new doctor
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

}
