package com.portafolio.appointments.dto.response;

import com.portafolio.appointments.model.AppointmentStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentResponse {

    private Long id;
    private LocalDateTime dateTime;
    private AppointmentStatus status;

    // Datos del cliente
    private Long clientId;
    private String clientName;

    // Datos del especialista
    private Long specialistId;
    private String specialistName;
    private String specialty;

    // Datos del servicio
    private String serviceName;
    private Integer durationMinutes;
    private BigDecimal price;
}