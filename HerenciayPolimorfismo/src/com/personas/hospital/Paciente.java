package com.personas.hospital;
public class Paciente extends PersonaHospital {
    public Paciente(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public String actividadHospital() {
        return "Recibe atención médica y seguimiento terapéutico.";
    }
}