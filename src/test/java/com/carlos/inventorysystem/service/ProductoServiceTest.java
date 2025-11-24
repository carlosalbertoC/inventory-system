package com.carlos.inventorysystem.service;

import com.carlos.inventorysystem.dto.response.ProductoResponse;
import com.carlos.inventorysystem.entity.Producto;
import com.carlos.inventorysystem.repository.CategoriaRepository;
import com.carlos.inventorysystem.repository.ProductoRepository;
import com.carlos.inventorysystem.repository.ProveedorRepository;
import com.carlos.inventorysystem.service.impl.ProductoServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @Mock
    private ProveedorRepository proveedorRepository;

    @InjectMocks
    private ProductoServiceImpl productoService;

    @Test
    public void testFindById_Success() {

        Producto p = new Producto();
        p.setId(1L);
        p.setNombre("Laptop Test");
        p.setPrecio(new BigDecimal("1000"));


        Mockito.when(productoRepository.findById(1L)).thenReturn(Optional.of(p));


        ProductoResponse res = productoService.findById(1L);


        Assertions.assertNotNull(res);
        Assertions.assertEquals("Laptop Test", res.getNombre());
    }

    @Test
    public void testFindById_NotFound() {
        Mockito.when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        Assertions.assertThrows(RuntimeException.class, () -> {
            productoService.findById(99L);
        });
    }
}