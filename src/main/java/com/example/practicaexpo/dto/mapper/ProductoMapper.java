package com.example.practicaexpo.dto.mapper;

import com.example.practicaexpo.dto.ProductoDTO;
import com.example.practicaexpo.entity.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * Mapper para conversiones entre Producto y ProductoDTO
 */
@Mapper(componentModel = "spring")
public interface ProductoMapper {
    ProductoDTO toDTO(Producto producto);
    Producto toEntity(ProductoDTO productoDTO);
    void updateEntityFromDTO(ProductoDTO productoDTO, @MappingTarget Producto producto);
}

