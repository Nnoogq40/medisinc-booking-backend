package com.portafolio.appointments.dto.request;

import lombok.*;
import java.time.LocalDateTime;
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAppointmentRequest {

    private Long clientId;
    private Long specialistId;
    private Long serviceId;
    private LocalDateTime dateTime;
}