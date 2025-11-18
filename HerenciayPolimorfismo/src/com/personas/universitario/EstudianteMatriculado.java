package com.personas.universitario;

public class EstudianteMatriculado extends Estudiante {
    public EstudianteMatriculado(String nombre, String apellido, String idUniversitario, String carrera) {
        super(nombre, apellido, idUniversitario, carrera);
    }

    @Override
    public String actividadPrincipal() {
        return "Asiste a clases presenciales y participa en actividades académicas.";
    }
}
