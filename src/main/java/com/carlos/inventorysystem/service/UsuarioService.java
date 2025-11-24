package com.carlos.inventorysystem.service;

import com.carlos.inventorysystem.entity.Usuario;

public interface UsuarioService {
    Usuario save(Usuario usuario);
    Usuario findByEmail(String email);
}
