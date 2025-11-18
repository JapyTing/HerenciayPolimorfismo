package com.personas.empleado;

public class EmpleadoBaseMasComision extends EmpleadoPorComision implements PorPagar {
    private double salarioBase;

    public EmpleadoBaseMasComision(String nombre, String apellido, String nss,
                                   double ventasBrutas, double tarifaComision, double salarioBase) {
        super(nombre, apellido, nss, ventasBrutas, tarifaComision);
        this.salarioBase = salarioBase;
    }

    public double obtenerSalarioBase() { return salarioBase; }
    public void establecerSalarioBase(double salarioBase) {
        if (salarioBase >= 0.0) this.salarioBase = salarioBase;
        else throw new IllegalArgumentException("Salario base >= 0.0");
    }

    @Override
    public double ingresos() {
        return obtenerSalarioBase() + super.ingresos();
    }

    @Override
    public String toString() {
        return String.format("empleado base mas comision: %s%nsalario base: $%.2f; ingresos totales: $%.2f",
            super.toString(), obtenerSalarioBase(), ingresos());
    }

    @Override
    public double obtenerMontoPago() {
        return 0;
    }
}
