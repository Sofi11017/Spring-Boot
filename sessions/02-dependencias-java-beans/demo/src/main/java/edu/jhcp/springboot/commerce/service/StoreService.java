package edu.jhcp.springboot.commerce.service;

import org.springframework.stereotype.Service;

import java.util.Map;

// Lab 1 — Información de la tienda por constructor
// @Service registra esta clase como bean de servicio en el contenedor de Spring.
@Service
public class StoreService {

    public Map<String, String> getStore() {
        return Map.of(
                "name", "Commerce API Store",
                "description", "Tienda de accesorios de tecnología",
                "city", "Bucaramanga"
        );
    }
}
