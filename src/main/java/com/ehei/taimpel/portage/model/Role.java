package com.ehei.taimpel.portage.model;

public enum Role {
    ADMIN("Administrateur"),
    USER("Utilisateur"),
    MANAGER("Manager"),
    CONSULTANT("Consultant");

    private final String label;

    Role(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
