package com.carlos.inventorysystem.controller;

import com.carlos.inventorysystem.dto.request.AuthRequest;
import com.carlos.inventorysystem.dto.response.AuthResponse;
import com.carlos.inventorysystem.entity.Role;
import com.carlos.inventorysystem.entity.Usuario;
import com.carlos.inventorysystem.repository.UsuarioRepository;
import com.carlos.inventorysystem.security.jwt.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails; // Importamos esto para limpiar el codigo
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UsuarioRepository usuarioRepository, BCryptPasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        // 1. Autenticar usando el email y password (va a la BD gracias a CustomUserDetailsService)
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        // 2. Obtener el usuario autenticado (Casteo limpio a UserDetails)
        UserDetails principal = (UserDetails) authentication.getPrincipal();

        // 3. Generar Token
        String token = jwtUtil.generateToken(principal.getUsername());

        // 4. Devolver Token
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Error: Email ya registrado");
        }
        Usuario u = new Usuario();
        u.setEmail(request.getEmail());
        u.setPassword(passwordEncoder.encode(request.getPassword()));
        u.setRole(Role.ROLE_USER); // Por defecto todos son usuarios normales
        usuarioRepository.save(u);
        return ResponseEntity.ok("Usuario registrado exitosamente");
    }
}