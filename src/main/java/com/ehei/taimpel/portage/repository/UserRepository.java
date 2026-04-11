package com.ehei.taimpel.portage.repository;

import com.ehei.taimpel.portage.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // Vérifie si un email existe déjà
    boolean existsByEmail(String email);

    // Recherche un utilisateur par email
    Optional<User> findByEmail(String email);

    // Recherche un utilisateur actif par email
    Optional<User> findByEmailAndActifTrue(String email);
}
