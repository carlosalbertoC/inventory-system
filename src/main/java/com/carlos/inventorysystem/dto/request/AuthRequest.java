package com.carlos.inventorysystem.dto.request;

public class AuthRequest {

    private String email;
    private String password;

    // Constructor vacío
    public AuthRequest() {
    }

    // Constructor con argumentos (opcional, pero útil)
    public AuthRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // --- GETTERS Y SETTERS MANUALES ---
    // (Esto es lo que te faltaba para que funcione .getEmail())

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}