package com.portafolio.appointments.service.impl;

import com.portafolio.appointments.dto.request.CreateAppointmentRequest;
import com.portafolio.appointments.dto.response.AppointmentResponse;
import com.portafolio.appointments.exception.AppointmentConflictException;
import com.portafolio.appointments.exception.BadRequestException;
import com.portafolio.appointments.exception.ResourceNotFoundException;
import com.portafolio.appointments.model.Appointment;
import com.portafolio.appointments.model.AppointmentStatus;
import com.portafolio.appointments.model.ServiceEntity;
import com.portafolio.appointments.model.Specialist;
import com.portafolio.appointments.model.User;
import com.portafolio.appointments.repository.AppointmentRepository;
import com.portafolio.appointments.repository.ServiceEntityRepository;
import com.portafolio.appointments.repository.SpecialistRepository;
import com.portafolio.appointments.repository.UserRepository;
import com.portafolio.appointments.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final SpecialistRepository specialistRepository;
    private final ServiceEntityRepository serviceEntityRepository;

    @Override
    @Transactional
    public AppointmentResponse createAppointment(CreateAppointmentRequest request) {

        // 1. Validar que la fecha no sea en el pasado
        if (request.getDateTime().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("No es posible agendar citas en fechas u horas pasadas.");
        }

        // 2. Buscar y validar existencia del cliente
        User client = userRepository.findById(request.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente no encontrado con id: " + request.getClientId()));

        // 3. Buscar y validar existencia del especialista
        Specialist specialist = specialistRepository.findById(request.getSpecialistId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Especialista no encontrado con id: " + request.getSpecialistId()));

        // 4. Buscar y validar existencia del servicio
        ServiceEntity service = serviceEntityRepository.findById(request.getServiceId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Servicio no encontrado con id: " + request.getServiceId()));

        // 5. Control de concurrencia: Bloqueo pesimista para verificar disponibilidad
        boolean isOccupied = appointmentRepository.existsBySpecialistAndDateTimeActive(
                specialist.getId(), request.getDateTime());

        if (isOccupied) {
            throw new AppointmentConflictException(
                    "El especialista " + specialist.getName() + " ya tiene un turno reservado para la fecha y hora seleccionadas.");
        }

        // 6. Construir y guardar la cita
        Appointment appointment = Appointment.builder()
                .client(client)
                .specialist(specialist)
                .service(service)
                .dateTime(request.getDateTime())
                .status(AppointmentStatus.CONFIRMED)
                .build();

        Appointment savedAppointment = appointmentRepository.save(appointment);

        // 7. Retornar DTO de respuesta
        return mapToResponse(savedAppointment);
    }

    @Override
    @Transactional(readOnly = true)
    public AppointmentResponse getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada con id: " + id));
        return mapToResponse(appointment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponse> getAppointmentsBySpecialist(Long specialistId) {
        if (!specialistRepository.existsById(specialistId)) {
            throw new ResourceNotFoundException("Especialista no encontrado con id: " + specialistId);
        }
        return appointmentRepository.findAll().stream()
                .filter(a -> a.getSpecialist().getId().equals(specialistId))
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponse> getAppointmentsByClient(Long clientId) {
        if (!userRepository.existsById(clientId)) {
            throw new ResourceNotFoundException("Cliente no encontrado con id: " + clientId);
        }
        return appointmentRepository.findByClientId(clientId).stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public AppointmentResponse cancelAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada con id: " + id));

        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new BadRequestException("La cita ya se encuentra cancelada.");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);
        Appointment updatedAppointment = appointmentRepository.save(appointment);

        return mapToResponse(updatedAppointment);
    }

    // Método helper para mapear Entidad -> DTO Response
    private AppointmentResponse mapToResponse(Appointment appointment) {
        return AppointmentResponse.builder()
                .id(appointment.getId())
                .dateTime(appointment.getDateTime())
                .status(appointment.getStatus())
                .clientId(appointment.getClient().getId())
                .clientName(appointment.getClient().getName())
                .specialistId(appointment.getSpecialist().getId())
                .specialistName(appointment.getSpecialist().getName())
                .specialty(appointment.getSpecialist().getSpecialty())
                .serviceName(appointment.getService().getName())
                .durationMinutes(appointment.getService().getDurationMinutes())
                .price(appointment.getService().getPrice())
                .build();
    }
}