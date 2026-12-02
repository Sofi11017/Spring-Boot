package edu.jhcp.springboot.commerce.controller;

import edu.jhcp.springboot.commerce.service.StoreService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

// Lab 1 — Información de la tienda por constructor
// @RestController registra el controlador como bean web en Spring.
@RestController
public class StoreController {

    // final garantiza que la dependencia obligatoria no cambie tras construir el controlador.
    private final StoreService storeService;

    // Spring crea el bean StoreService (@Service) y lo entrega automáticamente al único constructor.
    // Por eso no es necesario usar new StoreService() ni anotar el constructor con @Autowired.
    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @GetMapping("/api/store")
    public Map<String, String> store() {
        return storeService.getStore();
    }
}
