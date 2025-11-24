package com.carlos.inventorysystem.repository;

import com.carlos.inventorysystem.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {}
