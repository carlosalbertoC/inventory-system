package com.carlos.inventorysystem.service.impl;

import com.carlos.inventorysystem.dto.request.ProveedorRequest;
import com.carlos.inventorysystem.dto.response.ProveedorResponse;
import com.carlos.inventorysystem.entity.Proveedor;
import com.carlos.inventorysystem.exception.ResourceNotFoundException;
import com.carlos.inventorysystem.repository.ProveedorRepository;
import com.carlos.inventorysystem.service.ProveedorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public List<ProveedorResponse> findAll() {
        return proveedorRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProveedorResponse findById(Long id) {
        Proveedor prov = proveedorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado"));
        return mapToResponse(prov);
    }

    @Override
    public ProveedorResponse create(ProveedorRequest request) {
        Proveedor prov = new Proveedor();
        prov.setNombre(request.getNombre());
        prov.setRuc(request.getRuc());
        prov.setTelefono(request.getTelefono());
        prov.setDireccion(request.getDireccion());
        return mapToResponse(proveedorRepository.save(prov));
    }

    @Override
    public ProveedorResponse update(Long id, ProveedorRequest request) {
        Proveedor prov = proveedorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado"));

        prov.setNombre(request.getNombre());
        prov.setRuc(request.getRuc());
        prov.setTelefono(request.getTelefono());
        prov.setDireccion(request.getDireccion());

        return mapToResponse(proveedorRepository.save(prov));
    }

    @Override
    public void delete(Long id) {
        if (!proveedorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Proveedor no encontrado");
        }
        proveedorRepository.deleteById(id);
    }

    private ProveedorResponse mapToResponse(Proveedor p) {
        ProveedorResponse r = new ProveedorResponse();
        r.setId(p.getId());
        r.setNombre(p.getNombre());
        r.setRuc(p.getRuc());
        r.setTelefono(p.getTelefono());
        r.setDireccion(p.getDireccion());
        return r;
    }
}