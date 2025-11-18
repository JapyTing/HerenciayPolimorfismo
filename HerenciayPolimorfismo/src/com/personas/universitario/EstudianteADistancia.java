package com.personas.universitario;

public class EstudianteADistancia extends Estudiante {
    public EstudianteADistancia(String nombre, String apellido, String idUniversitario, String carrera) {
        super(nombre, apellido, idUniversitario, carrera);
    }

    @Override
    public String actividadPrincipal() {
        return "Realiza actividades académicas en línea y trabajos remotos.";
    }
}
