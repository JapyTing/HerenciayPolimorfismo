package com.personas.hospital;

public abstract class PersonaHospital {
    private String nombre;
    private int edad;

    public PersonaHospital(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String obtenerNombre() { return nombre; }
    public int obtenerEdad() { return edad; }

    @Override
    public String toString() {
        return String.format("%s (edad: %d)", obtenerNombre(), obtenerEdad());
    }

    public abstract String actividadHospital();
}