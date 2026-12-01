package edu.jhcp.springboot.commerce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

// @RestController: indica que esta clase atenderá solicitudes web y devolverá datos.
@RestController
public class WelcomeController {

    // @GetMapping: relaciona una dirección HTTP GET con un método Java.
    @GetMapping("/api/welcome")
    public Map<String,String> welcome() {
        // Map<String, String>: representa los datos que Spring convertirá automáticamente en JSON
        // mediante su infraestructura web.
        System.out.println( "WelcomeController.welcome()");
        return Map.of("message", "Bienvenido a nuestra tienda",
            "application", "Commerce API",
            "status", "running");
    }

    // Lab 1: Información de la tienda
    @GetMapping("/api/store")
    public Map<String, String> store() {
        return Map.of(
            "name", "TechNova Store",
            "description", "Tienda especializada en accesorios y dispositivos de tecnología",
            "city", "Cúcuta"
        );
    }

    // Lab 2: Datos de contacto
    @GetMapping("/api/contact")
    public Map<String, String> contact() {
        return Map.of(
            "email", "contacto@technova.example.com",
            "phone", "+57 300 123 4567",
            "address", "Av. 0 # 12-34, Centro"
        );
    }

    // Lab 3: Horarios de atención
    @GetMapping("/api/schedule")
    public Map<String, String> schedule() {
        return Map.of(
            "days", "Lunes a sábado",
            "openingTime", "08:00",
            "closingTime", "18:00"
        );
    }

    // Lab 4: Producto destacado
    @GetMapping("/api/product")
    public Map<String, Object> product() {
        return Map.of(
            "id", 1,
            "name", "Audífonos inalámbricos Pro",
            "price", new BigDecimal("149.90"),
            "available", true
        );
    }

    // Lab 5: Catálogo de productos
    @GetMapping("/api/catalog")
    public List<Map<String, Object>> catalog() {
        return List.of(
            product(),
            Map.of(
                "id", 2,
                "name", "Teclado mecánico compacto",
                "price", new BigDecimal("219.50"),
                "available", true
            ),
            Map.of(
                "id", 3,
                "name", "Mouse ergonómico inalámbrico",
                "price", new BigDecimal("89.00"),
                "available", false
            )
        );
    }
}
