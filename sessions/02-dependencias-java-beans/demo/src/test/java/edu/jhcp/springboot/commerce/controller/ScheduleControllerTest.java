package edu.jhcp.springboot.commerce.controller;

import edu.jhcp.springboot.commerce.service.ScheduleService;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Lab 3 — De campo a constructor y diagnóstico de IoC (prueba unitaria sin Spring)
// Prueba unitaria sin @SpringBootTest: comprueba la delegación sin arrancar el contexto de Spring.
class ScheduleControllerTest {

    private static class TestScheduleService extends ScheduleService {
        @Override
        public Map<String, String> getSchedule() {
            return Map.of(
                    "days", "Sábado",
                    "openingTime", "09:00",
                    "closingTime", "12:00"
            );
        }
    }

    @Test
    void returnsTheScheduleProvidedByItsCollaborator() {
        ScheduleService testService = new TestScheduleService();
        ScheduleController controller = new ScheduleController(testService);

        Map<String, String> expected = Map.of(
                "days", "Sábado",
                "openingTime", "09:00",
                "closingTime", "12:00"
        );

        assertEquals(expected, controller.schedule());
    }
}
