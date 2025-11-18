package com.personas.empleado;

public class PruebaInterfazPorPagar {
    public static void main(String[] args) {
        PorPagar[] objetosPorPagar = new PorPagar[4];

        objetosPorPagar[0] = new Factura("01234", "silla", 2, 375.00);
        objetosPorPagar[1] = new Factura("56789", "mesa", 1, 1240.00);
        objetosPorPagar[2] = new EmpleadoAsalariado("Luis", "Perez", "111-11-1111", 800.00);
        objetosPorPagar[3] = new EmpleadoBaseMasComision("Ana", "Gomez", "222-22-2222", 5000.00, 0.04, 300.00);

        System.out.println("Facturas y empleados procesados por la interfaz PorPagar:\n");

        for (PorPagar pagable : objetosPorPagar) {
            System.out.println(pagable.toString());
            System.out.printf("pagar: $%.2f%n%n", pagable.obtenerMontoPago());
        }
    }
}
