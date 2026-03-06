package com.example.practicaexpo.service;

import com.example.practicaexpo.entity.Producto;
import com.example.practicaexpo.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CacheConfig(cacheNames = "productos")
public class ProductoService {

    private final ProductoRepository productoRepository;

    @Cacheable(key = "'page_' + #page + '_size_' + #size")
    @Transactional(readOnly = true)
    public Page<Producto> listar(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return productoRepository.findByDisponibleTrue(pageable);
    }

    @CacheEvict(allEntries = true)
    @Transactional
    public Producto crear(Producto p) {
        return productoRepository.save(p);
    }

    @CacheEvict(allEntries = true)
    @Transactional
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}