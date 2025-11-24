package com.carlos.inventorysystem.service.impl;

import com.carlos.inventorysystem.dto.request.CategoriaRequest;
import com.carlos.inventorysystem.dto.response.CategoriaResponse;
import com.carlos.inventorysystem.entity.Categoria;
import com.carlos.inventorysystem.exception.ResourceNotFoundException;
import com.carlos.inventorysystem.repository.CategoriaRepository;
import com.carlos.inventorysystem.service.CategoriaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<CategoriaResponse> findAll() {
        return categoriaRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CategoriaResponse findById(Long id) {
        Categoria cat = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada"));
        return mapToResponse(cat);
    }

    @Override
    public CategoriaResponse create(CategoriaRequest request) {
        Categoria cat = new Categoria();
        cat.setNombre(request.getNombre());
        cat.setDescripcion(request.getDescripcion());
        return mapToResponse(categoriaRepository.save(cat));
    }

    @Override
    public CategoriaResponse update(Long id, CategoriaRequest request) {
        Categoria cat = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada"));

        cat.setNombre(request.getNombre());
        cat.setDescripcion(request.getDescripcion());
        return mapToResponse(categoriaRepository.save(cat));
    }

    @Override
    public void delete(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Categoria no encontrada");
        }


        categoriaRepository.deleteById(id);
    }

    private CategoriaResponse mapToResponse(Categoria c) {
        CategoriaResponse r = new CategoriaResponse();
        r.setId(c.getId());
        r.setNombre(c.getNombre());
        r.setDescripcion(c.getDescripcion());
        return r;
    }
}