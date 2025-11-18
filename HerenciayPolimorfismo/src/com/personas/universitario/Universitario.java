package com.personas.universitario;

public abstract class Universitario {
    private String nombre;
    private String apellido;
    private String idUniversitario;

    public Universitario(String nombre, String apellido, String idUniversitario) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.idUniversitario = idUniversitario;
    }

    public String obtenerNombre() { return nombre; }
    public String obtenerApellido() { return apellido; }
    public String obtenerID() { return idUniversitario; }

    @Override
    public String toString() {
        return String.format("%s %s (ID: %s)", obtenerNombre(), obtenerApellido(), obtenerID());
    }

    public abstract String actividadPrincipal();
}