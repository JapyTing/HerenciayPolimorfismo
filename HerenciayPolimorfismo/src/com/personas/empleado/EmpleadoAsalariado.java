package com.personas.empleado;

public class EmpleadoAsalariado extends Empleado implements PorPagar {
    private double salarioSemanal;

    public EmpleadoAsalariado(String nombre, String apellido, String nss, double salarioSemanal) {
        super(nombre, apellido, nss);
        this.salarioSemanal = salarioSemanal;
    }

    public double obtenerSalarioSemanal() { return salarioSemanal; }
    public void establecerSalarioSemanal(double salarioSemanal) {
        if (salarioSemanal >= 0.0) {
            this.salarioSemanal = salarioSemanal;
        } else {
            throw new IllegalArgumentException("El salario semanal debe ser >= 0.0");
        }
    }

    @Override
    public double ingresos() { return obtenerSalarioSemanal(); }

    @Override
    public String toString() {
        return String.format("empleado asalariado: %s%nsalario semanal: $%.2f",
            super.toString(), obtenerSalarioSemanal());
    }

    @Override
    public double obtenerMontoPago() {
        return 0;
    }
}
