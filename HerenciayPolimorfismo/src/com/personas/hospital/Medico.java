package com.personas.hospital;

public class Medico extends PersonaHospital {
    private String especialidad;

    public Medico(String nombre, int edad, String especialidad) {
        super(nombre, edad);
        this.especialidad = especialidad;
    }

    @Override
    public String actividadHospital() {
        return "Diagnostica y trata pacientes. Especialidad: " + especialidad;
    }
}