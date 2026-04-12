package com.ehei.taimpel.portage.controller;

import com.ehei.taimpel.portage.dto.RegisterDTO;
import com.ehei.taimpel.portage.dto.UserResponseDTO;
import com.ehei.taimpel.portage.exception.EmailAlreadyExistsException;
import com.ehei.taimpel.portage.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Endpoint pour l'inscription d'un consultant.
     * - Valide les champs envoyés
     * - Crée un compte inactif avec rôle CONSULTANT par défaut
     * - Retourne 201 si succès
     * - Retourne 409 si email déjà existant
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterDTO dto) {
        try {
            UserResponseDTO response = authService.register(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (EmailAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
}
