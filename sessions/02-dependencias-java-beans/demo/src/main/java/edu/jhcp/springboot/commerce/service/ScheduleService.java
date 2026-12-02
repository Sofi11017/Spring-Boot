package edu.jhcp.springboot.commerce.service;

import org.springframework.stereotype.Service;

import java.util.Map;

// Lab 3 — De campo a constructor y diagnóstico de IoC
// @Service registra esta clase como bean de servicio en el contenedor de Spring.
@Service
public class ScheduleService {

    public Map<String, String> getSchedule() {
        return Map.of(
                "days", "Lunes a viernes",
                "openingTime", "08:00",
                "closingTime", "18:00"
        );
    }
}
