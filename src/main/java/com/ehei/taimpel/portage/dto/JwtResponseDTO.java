package com.ehei.taimpel.portage.dto;

import lombok.Data;

/**
 * DTO utilisé pour la réponse après authentification.
 * Contient l'access token, le refresh token et le type de token.
 */
@Data
public class JwtResponseDTO {
    private String accessToken;
    private String refreshToken;
    private String tokenType = "Bearer";
}
