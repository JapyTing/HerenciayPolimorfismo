package com.personas.universitario;


public abstract class EmpleadoUniversidad extends Universitario {
    private double salarioMensual;

    public EmpleadoUniversidad(String nombre, String apellido, String idUniversitario, double salarioMensual) {
        super(nombre, apellido, idUniversitario);
        this.salarioMensual = salarioMensual;
    }

    public double obtenerSalarioMensual() { return salarioMensual; }

    @Override
    public String toString() {
        return String.format("Empleado: %s, salario mensual: $%.2f",
                super.toString(), obtenerSalarioMensual());
    }
}