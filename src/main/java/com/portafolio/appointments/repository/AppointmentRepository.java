package com.portafolio.appointments.repository;

import com.portafolio.appointments.model.Appointment;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Bloqueo pesimista: evita la condición de carrera al validar disponibilidad
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT COUNT(a) > 0 FROM Appointment a " +
            "WHERE a.specialist.id = :specialistId " +
            "AND a.dateTime = :dateTime " +
            "AND a.status != 'CANCELLED'")
    boolean existsBySpecialistAndDateTimeActive(
            @Param("specialistId") Long specialistId,
            @Param("dateTime") LocalDateTime dateTime
    );

    // Obtener la agenda de un especialista
    List<Appointment> findBySpecialistIdAndDateTimeBetween(
            Long specialistId,
            LocalDateTime start,
            LocalDateTime end
    );

    // Obtener las citas de un cliente
    List<Appointment> findByClientId(Long clientId);

    // Buscar todas las citas activas (no canceladas) de un especialista para una fecha específica
    @Query("SELECT a FROM Appointment a " +
            "WHERE a.specialist.id = :specialistId " +
            "AND a.dateTime BETWEEN :startOfDay AND :endOfDay " +
            "AND a.status != 'CANCELLED'")
    List<Appointment> findActiveAppointmentsBySpecialistAndDate(
            @Param("specialistId") Long specialistId,
            @Param("startOfDay") LocalDateTime startOfDay,
            @Param("endOfDay") LocalDateTime endOfDay
    );
}