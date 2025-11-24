package com.carlos.inventorysystem.repository;

import com.carlos.inventorysystem.entity.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductoRepository extends JpaRepository<Producto, Long> {


    Page<Producto> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);


    @Query(value = "SELECT p FROM Producto p WHERE (:categoriaId IS NULL OR p.categoria.id = :categoriaId) AND (:proveedorId IS NULL OR p.proveedor.id = :proveedorId)",
            countQuery = "SELECT count(p) FROM Producto p WHERE (:categoriaId IS NULL OR p.categoria.id = :categoriaId) AND (:proveedorId IS NULL OR p.proveedor.id = :proveedorId)")
    Page<Producto> search(@Param("categoriaId") Long categoriaId, @Param("proveedorId") Long proveedorId, Pageable pageable);
}