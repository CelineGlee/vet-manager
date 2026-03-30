package com.vet.pet_manager.service;

import com.vet.pet_manager.model.Appointment;

import com.vet.pet_manager.model.Doctor;
import com.vet.pet_manager.model.Pet;
import com.vet.pet_manager.model.dto.AppointmentDTO;
import com.vet.pet_manager.repository.AppointmentRepository;
import com.vet.pet_manager.repository.DoctorRepository;
import com.vet.pet_manager.repository.PetRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PetRepository petRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, PetRepository petRepository, DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.petRepository = petRepository;
        this.doctorRepository = doctorRepository;
    }

    public AppointmentDTO convertToDto (Appointment appointment) {
        return new AppointmentDTO(
                appointment.getId(),
                appointment.getAppointTime(),
                appointment.getPet().getName(),
                "Dr. " + appointment.getDoctor().getLastName(),
                appointment.getStatus()
        );
    }

    public List<AppointmentDTO> getAllAppointmentsDto() {
        return appointmentRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // get all appointments by doctor
    public List<AppointmentDTO> getAllAppointmentsByDoctorDto(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // get all appointments by owner
    public List<Appointment> getAllAppointmentsByOwner(Long ownerId) {
        return appointmentRepository.findByPetOwnerId(ownerId);
    }

    // save appointment
    public Appointment createAppointment(Appointment appointment){
        if (appointment.getPet() == null || appointment.getPet().getId() == null) {
            throw new IllegalArgumentException("You must select a Pet!");
        }
        if (appointment.getDoctor() == null || appointment.getDoctor().getId() == null) {
            throw new IllegalArgumentException("You must select a Doctor!");
        }
        Pet managedPet = petRepository.findById(appointment.getPet().getId())
                .orElseThrow(() -> new RuntimeException("Pet not found"));
        Doctor managedDoctor = doctorRepository.findById(appointment.getDoctor().getId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        appointment.setPet(managedPet);
        appointment.setDoctor(managedDoctor);

        return appointmentRepository.save(appointment);
    }

    // delete appointment
    public void deleteAppointment(Long id){
        if (!appointmentRepository.existsById(id)) {
            throw new RuntimeException("Appointment not6 fund");
        }
        appointmentRepository.deleteById(id);
    }

}
