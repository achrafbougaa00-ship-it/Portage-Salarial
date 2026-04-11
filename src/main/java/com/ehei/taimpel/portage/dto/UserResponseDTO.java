package com.ehei.taimpel.portage.dto;

import com.ehei.taimpel.portage.model.Role;
import java.time.LocalDateTime;

public class UserResponseDTO {

    private Integer id;
    private String email;
    private String nom;
    private String prenom;
    private String telephone;
    private Role role;
    private LocalDateTime dateCreation;
    private boolean actif;

    // Constructeurs
    public UserResponseDTO() {}

    public UserResponseDTO(Integer id, String email, String nom, String prenom,
                           String telephone, Role role, LocalDateTime dateCreation, boolean actif) {
        this.id = id;
        this.email = email;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.role = role;
        this.dateCreation = dateCreation;
        this.actif = actif;
    }

    // Getters et Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }
}
