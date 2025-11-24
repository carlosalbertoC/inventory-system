package com.carlos.inventorysystem.service;

import com.carlos.inventorysystem.dto.request.CategoriaRequest;
import com.carlos.inventorysystem.dto.response.CategoriaResponse;
import java.util.List;

public interface CategoriaService {
    List<CategoriaResponse> findAll();
    CategoriaResponse findById(Long id);
    CategoriaResponse create(CategoriaRequest request);
    CategoriaResponse update(Long id, CategoriaRequest request);
    void delete(Long id);
}