package com.personas.empleado;

public abstract class Empleado {
    private String nombre;
    private String apellido;
    private String nss; // número de seguro social

    public Empleado(String nombre, String apellido, String nss) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nss = nss;
    }

    public String obtenerNombre() { return nombre; }
    public String obtenerApellido() { return apellido; }
    public String obtenerNSS() { return nss; }

    @Override
    public String toString() {
        return String.format("%s %s%nnumero de seguro social: %s",
            obtenerNombre(), obtenerApellido(), obtenerNSS());
    }

    // Método abstracto que cada subclase implementa
    public abstract double ingresos();
}
