package com.carlos.inventorysystem.service;

import com.carlos.inventorysystem.dto.request.ProveedorRequest;
import com.carlos.inventorysystem.dto.response.ProveedorResponse;
import java.util.List;

public interface ProveedorService {
    List<ProveedorResponse> findAll();
    ProveedorResponse findById(Long id);
    ProveedorResponse create(ProveedorRequest request);
    ProveedorResponse update(Long id, ProveedorRequest request);
    void delete(Long id);
}