package com.personas.universitario;

public abstract class Estudiante extends Universitario {
    private String carrera;

    public Estudiante(String nombre, String apellido, String idUniversitario, String carrera) {
        super(nombre, apellido, idUniversitario);
        this.carrera = carrera;
    }

    public String obtenerCarrera() { return carrera; }

    @Override
    public String toString() {
        return String.format("Estudiante: %s, carrera: %s",
                super.toString(), obtenerCarrera());
    }
}
