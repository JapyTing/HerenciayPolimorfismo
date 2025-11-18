package com.personas.universitario;

public class Profesor extends EmpleadoUniversidad {
    private String especialidad;

    public Profesor(String nombre, String apellido, String idUniversitario, double salarioMensual, String especialidad) {
        super(nombre, apellido, idUniversitario, salarioMensual);
        this.especialidad = especialidad;
    }

    @Override
    public String actividadPrincipal() {
        return "Imparte clases, investiga y asesora a estudiantes. Especialidad: " + especialidad;
    }
}