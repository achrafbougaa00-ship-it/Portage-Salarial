package com.ehei.taimpel.portage.service;

import com.ehei.taimpel.portage.model.Utilisateur;
import com.ehei.taimpel.portage.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurService {

    private final UtilisateurRepository repository;

    // Constructeur avec injection du repository
    public UtilisateurService(UtilisateurRepository repository) {
        this.repository = repository;
    }

    // Récupérer tous les utilisateurs
    public List<Utilisateur> getAll() {
        return repository.findAll();
    }

    // Créer un nouvel utilisateur
    public Utilisateur create(Utilisateur utilisateur) {
        return repository.save(utilisateur);
    }

    // Récupérer un utilisateur par ID
    public Utilisateur getById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    // Supprimer un utilisateur par ID
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
