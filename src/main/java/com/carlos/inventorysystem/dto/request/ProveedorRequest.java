package com.carlos.inventorysystem.dto.request;

public class ProveedorRequest {
    private String nombre;
    private String ruc;
    private String telefono;
    private String direccion;

    public ProveedorRequest() {}

    // Getters y Setters manuales
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}