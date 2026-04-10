package com.ehei.taimpel.portage.controller;

import com.ehei.taimpel.portage.model.Utilisateur;
import com.ehei.taimpel.portage.service.UtilisateurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    private final UtilisateurService service;

    public UtilisateurController(UtilisateurService service) {
        this.service = service;
    }

    // Récupérer tous les utilisateurs
    @GetMapping
    public List<Utilisateur> getAll() {
        return service.getAll();
    }

    // Créer un nouvel utilisateur
    @PostMapping
    public Utilisateur create(@RequestBody Utilisateur utilisateur) {
        return service.create(utilisateur);
    }

    // Récupérer un utilisateur par ID
    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getById(@PathVariable Integer id) {
        Utilisateur utilisateur = service.getById(id);
        if (utilisateur != null) {
            return ResponseEntity.ok(utilisateur);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<Utilisateur> update(@PathVariable Integer id, @RequestBody Utilisateur utilisateur) {
        Utilisateur existing = service.getById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        // Mettre à jour les champs
        existing.setNom(utilisateur.getNom());
        existing.setEmail(utilisateur.getEmail());
        Utilisateur updated = service.create(existing);
        return ResponseEntity.ok(updated);
    }

    // Supprimer un utilisateur par ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
