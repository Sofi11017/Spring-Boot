package edu.jhcp.springboot.commerce.controller;

import edu.jhcp.springboot.commerce.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

// Lab 2 — Contacto mediante setter
@RestController
public class ContactController {

    // Sin final: Spring construye primero el controlador con el constructor por defecto
    // y después inyecta el colaborador mediante el setter.
    private ContactService contactService;

    // @Autowired indica a Spring que debe invocar este setter para entregar el bean ContactService.
    @Autowired
    public void setContactService(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/api/contact")
    public Map<String, String> contact() {
        return contactService.getContact();
    }
}
