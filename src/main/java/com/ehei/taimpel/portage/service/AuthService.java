package com.ehei.taimpel.portage.service;

import com.ehei.taimpel.portage.dto.RegisterDTO;
import com.ehei.taimpel.portage.dto.UserResponseDTO;
import com.ehei.taimpel.portage.exception.EmailAlreadyExistsException;
import com.ehei.taimpel.portage.mapper.UserMapper;
import com.ehei.taimpel.portage.model.Role;
import com.ehei.taimpel.portage.model.User;
import com.ehei.taimpel.portage.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * Service qui gère la logique métier d'inscription.
 * - Vérifie si l'email existe déjà (normalisé)
 * - Encode le mot de passe
 * - Attribue le rôle CONSULTANT par défaut
 * - Crée un compte inactif
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserResponseDTO register(RegisterDTO dto) {
        // ✅ Normalisation de l'email (trim + lowercase)
        String email = dto.getEmail().trim().toLowerCase();

        // Vérification email existant
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Email déjà utilisé");
        }

        // Conversion DTO → Entité
        User user = userMapper.toEntity(dto);

        // Encodage du mot de passe
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        // Rôle par défaut et état du compte
        user.setRole(Role.CONSULTANT);
        user.setActif(false);
        user.setDateCreation(LocalDateTime.now());

        // ✅ Sauvegarde avec email normalisé
        user.setEmail(email);
        User saved = userRepository.save(user);

        // Conversion Entité → DTO de réponse
        return userMapper.toResponse(saved);
    }
}
