package com.vet.pet_manager.repository;

import com.vet.pet_manager.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDoctorId(Long doctorId);
    List<Appointment> findByPetOwnerId(Long ownerId);

    // Check if the appointment is available for the doctor or during a specific period
    @Query("SELECT COUNT(a) > 0 FROM Appointment a WHERE a.doctor.id = :doctorId AND a.appointTime = :localDateTime")
    boolean haveAppointedByDoctor(Long doctorId, LocalDateTime localDateTime);
}

