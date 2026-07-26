package com.portafolio.appointments.config;

import com.portafolio.appointments.model.ServiceEntity;
import com.portafolio.appointments.model.Specialist;
import com.portafolio.appointments.model.User;
import com.portafolio.appointments.repository.ServiceEntityRepository;
import com.portafolio.appointments.repository.SpecialistRepository;
import com.portafolio.appointments.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final SpecialistRepository specialistRepository;
    private final ServiceEntityRepository serviceEntityRepository;

    @Override
    public void run(String... args) throws Exception {

        // 1. Insertar Cliente de prueba
        if (userRepository.count() == 0) {
            User user = User.builder()
                    .name("Carlos Mendoza")
                    .email("carlos.mendoza@email.com")
                    .phone("3001234567")
                    .build();
            userRepository.save(user);
        }

        // 2. Insertar Especialista de prueba
        if (specialistRepository.count() == 0) {
            Specialist specialist = Specialist.builder()
                    .name("Dra. Elena Gómez")
                    .specialty("Medicina General")
                    .email("elena.gomez@empresa.com")
                    .build();
            specialistRepository.save(specialist);
        }

        // 3. Insertar Servicio de prueba
        if (serviceEntityRepository.count() == 0) {
            ServiceEntity service = ServiceEntity.builder()
                    .name("Consulta de Evaluación")
                    .durationMinutes(45)
                    .price(new BigDecimal("120000.00"))
                    .build();
            serviceEntityRepository.save(service);
        }

        System.out.println(" ¡Datos iniciales creados exitosamente en la base de datos!");
    }
}