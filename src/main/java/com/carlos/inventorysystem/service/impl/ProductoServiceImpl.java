package com.carlos.inventorysystem.service.impl;

import com.carlos.inventorysystem.dto.request.ProductoRequest;
import com.carlos.inventorysystem.dto.response.ProductoResponse;
import com.carlos.inventorysystem.entity.Categoria;
import com.carlos.inventorysystem.entity.Producto;
import com.carlos.inventorysystem.entity.Proveedor;
import com.carlos.inventorysystem.exception.ResourceNotFoundException;
import com.carlos.inventorysystem.repository.CategoriaRepository;
import com.carlos.inventorysystem.repository.ProductoRepository;
import com.carlos.inventorysystem.repository.ProveedorRepository;
import com.carlos.inventorysystem.service.ProductoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProveedorRepository proveedorRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository,
                               CategoriaRepository categoriaRepository,
                               ProveedorRepository proveedorRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public ProductoResponse create(ProductoRequest request) {
        Categoria cat = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada"));
        Proveedor prov = proveedorRepository.findById(request.getProveedorId())
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado"));

        Producto p = new Producto();
        p.setNombre(request.getNombre());
        p.setStock(request.getStock());
        p.setPrecio(request.getPrecio());
        p.setCategoria(cat);
        p.setProveedor(prov);

        Producto saved = productoRepository.save(p);
        return mapToResponse(saved);
    }

    @Override
    public ProductoResponse update(Long id, ProductoRequest request) {
        Producto existing = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        if (request.getNombre() != null) existing.setNombre(request.getNombre());
        if (request.getStock() != null) existing.setStock(request.getStock());
        if (request.getPrecio() != null) existing.setPrecio(request.getPrecio());
        if (request.getCategoriaId() != null) {
            Categoria cat = categoriaRepository.findById(request.getCategoriaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada"));
            existing.setCategoria(cat);
        }
        if (request.getProveedorId() != null) {
            Proveedor prov = proveedorRepository.findById(request.getProveedorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado"));
            existing.setProveedor(prov);
        }

        Producto saved = productoRepository.save(existing);
        return mapToResponse(saved);
    }

    @Override
    public void delete(Long id) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        productoRepository.delete(p);
    }

    @Override
    public ProductoResponse findById(Long id) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        return mapToResponse(p);
    }

    @Override
    public List<ProductoResponse> findAll() {
        return productoRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Page<ProductoResponse> search(String nombre, Long categoriaId, Long proveedorId, Pageable pageable) {
        Page<Producto> page;
        if (nombre != null && !nombre.isBlank()) {
            page = productoRepository.findByNombreContainingIgnoreCase(nombre, pageable);
        } else {
            page = productoRepository.search(categoriaId, proveedorId, pageable);
        }
        // Magia de Spring: Convierte la Pagina de Entidad a Pagina de DTO
        return page.map(this::mapToResponse);
    }

    private ProductoResponse mapToResponse(Producto p) {
        ProductoResponse r = new ProductoResponse();
        r.setId(p.getId());
        r.setNombre(p.getNombre());
        r.setStock(p.getStock());
        r.setPrecio(p.getPrecio());
        if (p.getCategoria() != null) {
            r.setCategoriaId(p.getCategoria().getId());
            r.setCategoriaNombre(p.getCategoria().getNombre());
        }
        if (p.getProveedor() != null) {
            r.setProveedorId(p.getProveedor().getId());
            r.setProveedorNombre(p.getProveedor().getNombre());
        }
        return r;
    }
}