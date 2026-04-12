package com.ehei.taimpel.portage.exception;

/**
 * Exception personnalisée levée lorsqu'un email existe déjà en base.
 * Utilisée dans AuthService pour gérer l'inscription.
 */
public class EmailAlreadyExistsException extends RuntimeException {

    public EmailAlreadyExistsException(String message) {
        super(message);
    }
}
