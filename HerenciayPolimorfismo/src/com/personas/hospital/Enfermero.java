package com.personas.hospital;
public class Enfermero extends PersonaHospital {
    public Enfermero(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public String actividadHospital() {
        return "Supervisa signos vitales y asiste en el cuidado del paciente.";
    }
}