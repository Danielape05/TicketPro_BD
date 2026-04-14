package com.ticketpro.logic;

import com.ticketpro.repository.EventoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
@EnableAsync
public class DataInitializer {

    @Bean
    CommandLineRunner initData(SistemaEventos sistema, EventoRepository eventoRepository) {
        return args -> {
            // Corre en hilo separado para no bloquear la interfaz
            new Thread(() -> {
                try {
                    if (eventoRepository.count() > 0) {
                        System.out.println("✅ Base de datos ya tiene datos. Saltando inicialización.");
                        return;
                    }

                    System.out.println("⏳ Cargando datos iniciales en segundo plano...");

                    sistema.crearEvento(
                            "Concierto de Salsa",
                            LocalDate.of(2026, 6, 13),
                            LocalTime.of(20, 0),
                            "Movistar Arena",
                            "Aguila",
                            10, 5, 5
                    );
                    sistema.crearEvento(
                            "Festival Electronico",
                            LocalDate.of(2026, 2, 5),
                            LocalTime.of(18, 0),
                            "Parque Simon Bolivar",
                            "Red Bull",
                            0, 0, 0
                    );
                    sistema.crearEvento(
                            "Rock al Parque",
                            LocalDate.of(2026, 8, 20),
                            LocalTime.of(14, 0),
                            "Parque Metropolitano",
                            "Postobón",
                            10, 5, 5
                    );

                    System.out.println("✅ Datos iniciales cargados correctamente.");
                } catch (Exception e) {
                    System.out.println("❌ Error al cargar datos: " + e.getMessage());
                }
            }).start();
        };
    }
}