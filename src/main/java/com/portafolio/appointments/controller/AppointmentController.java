package com.portafolio.appointments.controller;

import com.portafolio.appointments.dto.request.CreateAppointmentRequest;
import com.portafolio.appointments.dto.response.AppointmentResponse;
import com.portafolio.appointments.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    // 1. Crear / Agendar una nueva cita
    @PostMapping
    public ResponseEntity<AppointmentResponse> createAppointment(@RequestBody CreateAppointmentRequest request) {
        AppointmentResponse response = appointmentService.createAppointment(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 2. Obtener cita por ID
    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponse> getAppointmentById(@PathVariable Long id) {
        AppointmentResponse response = appointmentService.getAppointmentById(id);
        return ResponseEntity.ok(response);
    }

    // 3. Obtener citas de un especialista
    @GetMapping("/specialist/{specialistId}")
    public ResponseEntity<List<AppointmentResponse>> getAppointmentsBySpecialist(@PathVariable Long specialistId) {
        List<AppointmentResponse> responses = appointmentService.getAppointmentsBySpecialist(specialistId);
        return ResponseEntity.ok(responses);
    }

    // 4. Obtener citas de un cliente
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<AppointmentResponse>> getAppointmentsByClient(@PathVariable Long clientId) {
        List<AppointmentResponse> responses = appointmentService.getAppointmentsByClient(clientId);
        return ResponseEntity.ok(responses);
    }

    // 5. Cancelar cita
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<AppointmentResponse> cancelAppointment(@PathVariable Long id) {
        AppointmentResponse response = appointmentService.cancelAppointment(id);
        return ResponseEntity.ok(response);
    }
}