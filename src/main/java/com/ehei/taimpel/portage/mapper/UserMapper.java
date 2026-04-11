package com.ehei.taimpel.portage.mapper;

import com.ehei.taimpel.portage.dto.UserCreateDTO;
import com.ehei.taimpel.portage.dto.UserResponseDTO;
import com.ehei.taimpel.portage.dto.UserUpdateDTO;
import com.ehei.taimpel.portage.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dateCreation", ignore = true)
    @Mapping(target = "actif", ignore = true) // géré par défaut dans l'entité
    @Mapping(target = "password", ignore = true) // encodé dans UserService
    User toEntity(UserCreateDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dateCreation", ignore = true)
    @Mapping(target = "password", ignore = true)
    void updateEntityFromDto(UserUpdateDTO dto, @MappingTarget User user);

    UserResponseDTO toResponse(User user);
}
