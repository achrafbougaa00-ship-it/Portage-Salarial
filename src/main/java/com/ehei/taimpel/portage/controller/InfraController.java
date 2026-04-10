package com.ehei.taimpel.portage.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:5173") // ✅ autorise ton frontend
@RequestMapping("/infra")
public class InfraController {

    @GetMapping("/status")
    public Map<String, Object> getInfraStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("database", "taimpel_portage");   // nom de ta base
        status.put("status", "connected");           // état de la connexion
        status.put("hibernate", "validate");         // état d’Hibernate
        status.put("flyway", "ok");                  // état de Flyway
        return status;
    }
}
