package com.example.practicaexpo.repository;

import  com.example.practicaexpo.entity.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repositorio JPA con soporte nativo de paginación (Pageable).
 * Spring Data genera las consultas automáticamente en tiempo de compilación.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Consulta derivada: buscar por email
    Optional<Usuario> findByEmail(String email);

    // Consulta paginada: listar sólo usuarios activos
    Page<Usuario> findByActivoTrue(Pageable pageable);

    // Verificar existencia por email
    boolean existsByEmail(String email);
}
