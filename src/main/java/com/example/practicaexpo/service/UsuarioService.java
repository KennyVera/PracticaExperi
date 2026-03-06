package com.example.practicaexpo.service;

import  com.example.practicaexpo.entity.Usuario;
import com.example.practicaexpo.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * Capa de servicio con lógica de negocio y caché integrada.
 *
 * @CacheConfig define el nombre del caché para todos los métodos.
 * @Cacheable  → almacena el resultado; evita consultas repetidas a BD.
 * @CacheEvict → invalida el caché al modificar datos.
 */
@Service
@RequiredArgsConstructor
@CacheConfig(cacheNames = "usuarios")
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    /**
     * Listar usuarios con paginación y caché.
     * @param page   Número de página (0-indexed)
     * @param size   Tamaño de página
     * @param sortBy Campo de ordenamiento
     */
    @Cacheable(key = "'page_' + #page + '_size_' + #size")
    @Transactional(readOnly = true)
    public Page<Usuario> listarUsuarios(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        return usuarioRepository.findByActivoTrue(pageable);
    }

    /**
     * Obtener usuario por ID con caché individual.
     */
    @Cacheable(key = "#id")
    @Transactional(readOnly = true)
    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + id));
    }

    /**
     * Crear nuevo usuario e invalidar el caché de listado.
     */
    @CacheEvict(allEntries = true)
    @Transactional
    public Usuario crearUsuario(Usuario usuario) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("Email ya registrado: " + usuario.getEmail());
        }
        return usuarioRepository.save(usuario);
    }

    /**
     * Actualizar usuario e invalidar su entrada en caché.
     */
    @CacheEvict(key = "#id")
    @Transactional
    public Usuario actualizarUsuario(Long id, Usuario datos) {
        Usuario usuario = obtenerPorId(id);
        usuario.setNombre(datos.getNombre());
        usuario.setEmail(datos.getEmail());
        usuario.setRol(datos.getRol());
        return usuarioRepository.save(usuario);
    }

    /**
     * Eliminación lógica (soft delete) e invalidar caché.
     */
    @CacheEvict(allEntries = true)
    @Transactional
    public void eliminarUsuario(Long id) {
        Usuario usuario = obtenerPorId(id);
        usuario.setActivo(false); // Soft delete
        usuarioRepository.save(usuario);
    }
}
