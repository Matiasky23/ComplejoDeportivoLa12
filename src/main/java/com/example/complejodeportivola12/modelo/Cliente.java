package com.example.complejodeportivola12.modelo;

public class Cliente {
    private String rut;
    private String nombreCompleto;
    private String telefono;
    private String correo;

    public Cliente(String rut, String nombreCompleto, String telefono, String correo) {
        this.rut = rut;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.correo = correo;
    }

    public boolean coincideBusqueda(String texto) {
        return rut.toLowerCase().contains(texto.toLowerCase()) ||
                nombreCompleto.toLowerCase().contains(texto.toLowerCase());
    }

    public boolean coincideBusqueda(String rutExacto, boolean exacto) {
        return exacto ? this.rut.equalsIgnoreCase(rutExacto) : coincideBusqueda(rutExacto);
    }

    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    @Override
    public String toString() {
        return nombreCompleto + " (" + rut + ")";
    }
}