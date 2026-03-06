package com.example.practicaexpo.repository;

import com.example.practicaexpo.entity.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Spring Data JPA construye automáticamente la consulta SQL basada en el nombre del método
    Page<Producto> findByDisponibleTrue(Pageable pageable);

}