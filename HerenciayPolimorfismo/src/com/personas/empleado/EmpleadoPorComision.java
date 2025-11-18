package com.personas.empleado;

public class EmpleadoPorComision extends Empleado {
    private double ventasBrutas;
    private double tarifaComision;

    public EmpleadoPorComision(String nombre, String apellido, String nss,
                               double ventasBrutas, double tarifaComision) {
        super(nombre, apellido, nss);
        this.ventasBrutas = ventasBrutas;
        this.tarifaComision = tarifaComision;
    }

    public double obtenerVentasBrutas() { return ventasBrutas; }
    public double obtenerTarifaComision() { return tarifaComision; }

    public void establecerVentasBrutas(double ventasBrutas) {
        if (ventasBrutas >= 0.0) this.ventasBrutas = ventasBrutas;
        else throw new IllegalArgumentException("Ventas brutas >= 0.0");
    }

    public void establecerTarifaComision(double tarifaComision) {
        if (tarifaComision > 0.0 && tarifaComision < 1.0) this.tarifaComision = tarifaComision;
        else throw new IllegalArgumentException("Tarifa de comision > 0.0 y < 1.0");
    }

    @Override
    public double ingresos() {
        return obtenerTarifaComision() * obtenerVentasBrutas();
    }

    @Override
    public String toString() {
        return String.format("empleado por comision: %s%nventas brutas: $%.2f; tarifa de comision: %.2f; ingresos: $%.2f",
            super.toString(), obtenerVentasBrutas(), obtenerTarifaComision(), ingresos());
    }
}
