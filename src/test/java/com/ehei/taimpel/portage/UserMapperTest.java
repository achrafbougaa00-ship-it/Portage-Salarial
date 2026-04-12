package com.ehei.taimpel.portage;

import com.ehei.taimpel.portage.dto.RegisterDTO;
import com.ehei.taimpel.portage.dto.UserResponseDTO;
import com.ehei.taimpel.portage.model.Role;
import com.ehei.taimpel.portage.model.User;
import com.ehei.taimpel.portage.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class UserMapperTest {

    @Autowired
    private UserMapper mapper;

    @Test
    void testToEntityFromRegisterDTO() {
        RegisterDTO dto = new RegisterDTO();
        dto.setEmail("achraf@example.com");
        dto.setPassword("1234");
        dto.setNom("Achraf");
        dto.setPrenom("Test");
        dto.setTelephone("0600000000");

        User user = mapper.toEntity(dto);

        assertThat(user).isNotNull();
        assertThat(user.getEmail()).isEqualTo("achraf@example.com");
        assertThat(user.getNom()).isEqualTo("Achraf");
        assertThat(user.getPrenom()).isEqualTo("Test");
        // Le rôle est défini dans AuthService, donc pas testé ici
    }

    @Test
    void testToResponseDTO() {
        User user = new User();
        user.setId(1);
        user.setEmail("achraf@example.com");
        user.setNom("Achraf");
        user.setPrenom("Test");
        user.setTelephone("0600000000");
        user.setRole(Role.USER);

        UserResponseDTO response = mapper.toResponse(user);

        assertThat(response).isNotNull();
        assertThat(response.getId()).isEqualTo(1);
        assertThat(response.getEmail()).isEqualTo("achraf@example.com");
        assertThat(response.getNom()).isEqualTo("Achraf");
        assertThat(response.getPrenom()).isEqualTo("Test");
        assertThat(response.getRole()).isEqualTo(Role.USER);
    }
}
