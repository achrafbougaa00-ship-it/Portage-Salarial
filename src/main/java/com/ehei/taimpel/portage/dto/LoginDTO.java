package com.ehei.taimpel.portage.dto;

import lombok.Data;

/**
 * DTO utilisé pour la connexion (login).
 * Contient l'email et le mot de passe envoyés par l'utilisateur.
 */
@Data
public class LoginDTO {
    private String email;
    private String password;
}

