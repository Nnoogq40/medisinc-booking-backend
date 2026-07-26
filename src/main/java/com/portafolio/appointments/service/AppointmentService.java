package com.portafolio.appointments.service;

import com.portafolio.appointments.dto.request.CreateAppointmentRequest;
import com.portafolio.appointments.dto.response.AppointmentResponse;

import java.util.List;

public interface AppointmentService {

    AppointmentResponse createAppointment(CreateAppointmentRequest request);

    AppointmentResponse getAppointmentById(Long id);

    List<AppointmentResponse> getAppointmentsBySpecialist(Long specialistId);

    List<AppointmentResponse> getAppointmentsByClient(Long clientId);

    AppointmentResponse cancelAppointment(Long id);
}