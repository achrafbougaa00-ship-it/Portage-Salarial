package com.ehei.taimpel.portage.service;

import com.ehei.taimpel.portage.dto.RegisterDTO;
import com.ehei.taimpel.portage.dto.UserUpdateDTO;
import com.ehei.taimpel.portage.dto.UserResponseDTO;
import com.ehei.taimpel.portage.exception.EmailAlreadyExistsException;
import com.ehei.taimpel.portage.mapper.UserMapper;
import com.ehei.taimpel.portage.model.User;
import com.ehei.taimpel.portage.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;
    private final UserMapper mapper;
    private final BCryptPasswordEncoder encoder;

    public UserService(UserRepository repository, UserMapper mapper, BCryptPasswordEncoder encoder) {
        this.repository = repository;
        this.mapper = mapper;
        this.encoder = encoder;
    }

    /**
     * Créer un nouvel utilisateur (inscription consultant)
     */
    public UserResponseDTO create(RegisterDTO dto) {
        if (repository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException("Email déjà utilisé : " + dto.getEmail());
        }
        User user = mapper.toEntity(dto);
        user.setPassword(encoder.encode(dto.getPassword())); // encodage BCrypt
        user.setActif(false); // compte inactif par défaut
        return mapper.toResponse(repository.save(user));
    }

    /**
     * Mettre à jour un utilisateur existant
     */
    public UserResponseDTO update(Integer id, UserUpdateDTO dto) {
        User existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable avec l'id : " + id));

        // Mise à jour des champs
        existing.setNom(dto.getNom());
        existing.setPrenom(dto.getPrenom());
        existing.setTelephone(dto.getTelephone());
        existing.setRole(dto.getRole());
        existing.setActif(dto.isActif());

        return mapper.toResponse(repository.save(existing));
    }

    /**
     * Récupérer un utilisateur par ID
     */
    public UserResponseDTO getById(Integer id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable avec l'id : " + id));
    }

    /**
     * Récupérer tous les utilisateurs
     */
    public List<UserResponseDTO> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    /**
     * Supprimer un utilisateur par ID
     */
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Impossible de supprimer : utilisateur introuvable avec l'id : " + id);
        }
        repository.deleteById(id);
    }
}
