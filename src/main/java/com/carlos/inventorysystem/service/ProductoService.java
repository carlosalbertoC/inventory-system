package com.carlos.inventorysystem.service;

import com.carlos.inventorysystem.dto.request.ProductoRequest;
import com.carlos.inventorysystem.dto.response.ProductoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ProductoService {
    ProductoResponse create(ProductoRequest request);
    ProductoResponse update(Long id, ProductoRequest request);
    void delete(Long id);
    ProductoResponse findById(Long id);
    List<ProductoResponse> findAll();


    Page<ProductoResponse> search(String nombre, Long categoriaId, Long proveedorId, Pageable pageable);
}