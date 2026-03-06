package com.example.practicaexpo.dto.mapper;

import com.example.practicaexpo.dto.UsuarioDTO;
import com.example.practicaexpo.entity.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * Mapper para conversiones entre Usuario y UsuarioDTO
 */
@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    UsuarioDTO toDTO(Usuario usuario);
    Usuario toEntity(UsuarioDTO usuarioDTO);
    void updateEntityFromDTO(UsuarioDTO usuarioDTO, @MappingTarget Usuario usuario);
}

