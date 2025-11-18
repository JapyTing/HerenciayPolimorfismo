package com.personas.empleado;

public class EmpleadoPorHoras extends Empleado {
    private double sueldoPorHora;
    private double horasTrabajadas;

    public EmpleadoPorHoras(String nombre, String apellido, String nss,
                            double sueldoPorHora, double horasTrabajadas) {
        super(nombre, apellido, nss);
        this.sueldoPorHora = sueldoPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    public double obtenerSueldoPorHora() { return sueldoPorHora; }
    public double obtenerHorasTrabajadas() { return horasTrabajadas; }

    public void establecerSueldoPorHora(double sueldoPorHora) {
        if (sueldoPorHora >= 0.0) this.sueldoPorHora = sueldoPorHora;
        else throw new IllegalArgumentException("Sueldo por hora >= 0.0");
    }

    public void establecerHorasTrabajadas(double horasTrabajadas) {
        if (horasTrabajadas >= 0.0 && horasTrabajadas <= 168.0) this.horasTrabajadas = horasTrabajadas;
        else throw new IllegalArgumentException("Horas entre 0 y 168");
    }

    @Override
    public double ingresos() {
        if (obtenerHorasTrabajadas() <= 40)
            return obtenerSueldoPorHora() * obtenerHorasTrabajadas();
        else
            return 40 * obtenerSueldoPorHora() + (obtenerHorasTrabajadas() - 40) * obtenerSueldoPorHora() * 1.5;
    }

    @Override
    public String toString() {
        return String.format("empleado por horas: %s%nhoras trabajadas: %.2f; pago por hora: $%.2f; ingresos: $%.2f",
            super.toString(), obtenerHorasTrabajadas(), obtenerSueldoPorHora(), ingresos());
    }
}
