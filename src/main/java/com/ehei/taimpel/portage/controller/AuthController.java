package com.ehei.taimpel.portage.controller;

import com.ehei.taimpel.portage.dto.RegisterDTO;
import com.ehei.taimpel.portage.dto.UserResponseDTO;
import com.ehei.taimpel.portage.dto.LoginDTO;
import com.ehei.taimpel.portage.dto.JwtResponseDTO;
import com.ehei.taimpel.portage.exception.EmailAlreadyExistsException;
import com.ehei.taimpel.portage.model.User;
import com.ehei.taimpel.portage.repository.UserRepository;
import com.ehei.taimpel.portage.service.AuthService;
import com.ehei.taimpel.portage.service.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    /**
     * ✅ Endpoint pour l'inscription
     * L'utilisateur est créé actif par défaut
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterDTO dto) {
        try {
            UserResponseDTO response = authService.register(dto);
            // ⚡ Assurer que l'utilisateur est actif
            User user = userRepository.findByEmail(dto.getEmail()).orElse(null);
            if (user != null) {
                user.setActif(true);
                userRepository.save(user);
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (EmailAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email déjà utilisé");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de l'inscription");
        }
    }

    /**
     * ✅ Endpoint pour la connexion
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto) {
        try {
            User user = userRepository.findByEmail(dto.getEmail())
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

            if (!user.isActif()) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Compte inactif, activation requise");
            }

            if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Mot de passe incorrect");
            }

            Map<String, Object> claims = new HashMap<>();
            claims.put("userId", user.getId());
            claims.put("email", user.getEmail());
            claims.put("role", user.getRole().name());

            String accessToken = jwtService.generateAccessToken(claims, user.getEmail());
            String refreshToken = jwtService.generateRefreshToken(user.getEmail());

            JwtResponseDTO response = new JwtResponseDTO();
            response.setAccessToken(accessToken);
            response.setRefreshToken(refreshToken);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Erreur d'authentification : " + e.getMessage());
        }
    }


    /**
     * ✅ Endpoint pour rafraîchir le token
     */
//    @PostMapping("/refresh")
//    public ResponseEntity<?> refresh(@RequestBody Map<String, String> request) {
//        String refreshToken = request.get("refreshToken");
//        try {
//            boolean claims = jwtService.validateToken(refreshToken);
//            String newAccessToken = jwtService.generateAccessToken(new HashMap<>(), claims.getSubject());
//
//            JwtResponseDTO response = new JwtResponseDTO();
//            response.setAccessToken(newAccessToken);
//            response.setRefreshToken(refreshToken);
//
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Refresh token invalide ou expiré");
//        }
//    }

    /**
     * ✅ Endpoint de test sécurisé
     */
    @GetMapping("/secure/hello")
    public ResponseEntity<?> helloSecure() {
        return ResponseEntity.ok("Accès autorisé avec un token valide !");
    }

    /**
     * ✅ Endpoint pour activer manuellement un utilisateur
     */
    @PutMapping("/activate/{id}")
    public ResponseEntity<?> activateUser(@PathVariable Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        user.setActif(true);
        userRepository.save(user);
        return ResponseEntity.ok("Utilisateur activé !");
    }
}

