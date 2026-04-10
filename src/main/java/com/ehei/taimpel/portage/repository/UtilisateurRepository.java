package com.ehei.taimpel.portage.repository;

import com.ehei.taimpel.portage.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
    public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {
}
