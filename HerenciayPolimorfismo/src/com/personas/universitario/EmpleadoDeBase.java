package com.personas.universitario;

public class EmpleadoDeBase extends EmpleadoUniversidad {
    public EmpleadoDeBase(String nombre, String apellido, String idUniversitario, double salarioMensual) {
        super(nombre, apellido, idUniversitario, salarioMensual);
    }

    @Override
    public String actividadPrincipal() {
        return "Realiza labores administrativas y de apoyo dentro de la universidad.";
    }
}