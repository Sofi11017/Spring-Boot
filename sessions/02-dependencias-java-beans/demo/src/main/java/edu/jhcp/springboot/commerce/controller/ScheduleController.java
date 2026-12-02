package edu.jhcp.springboot.commerce.controller;

import edu.jhcp.springboot.commerce.service.ScheduleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

// Lab 3 — De campo a constructor y diagnóstico de IoC (versión final por constructor)
@RestController
public class ScheduleController {

    // Versión final por constructor: dependencia explícita e inmutable (final).
    private final ScheduleService scheduleService;

    // Al haber un único constructor, Spring inyecta el bean ScheduleService sin requerir @Autowired.
    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @GetMapping("/api/schedule")
    public Map<String, String> schedule() {
        return scheduleService.getSchedule();
    }
}
