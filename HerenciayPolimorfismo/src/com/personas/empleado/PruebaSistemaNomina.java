package com.personas.empleado;

public class PruebaSistemaNomina {
    public static void main(String[] args) {
        Empleado[] empleados = new Empleado[4];

        empleados[0] = new EmpleadoAsalariado("John", "Smith", "111-11-1111", 800.00);
        empleados[1] = new EmpleadoPorHoras("Karen", "Price", "222-22-2222", 16.75, 40);
        empleados[2] = new EmpleadoPorComision("Sue", "Jones", "333-33-3333", 10000, 0.06);
        empleados[3] = new EmpleadoBaseMasComision("Bob", "Lewis", "444-44-4444", 5000, 0.04, 300);

        System.out.println("Empleados procesados en forma polimorfica:\n");

        for (Empleado empleado : empleados) {
            System.out.println(empleado.toString());
            System.out.printf("ingresos: $%.2f%n%n", empleado.ingresos());
        }

        // Aumentar salario base del empleado 3 (index 3) en 10%
        Empleado empleado3 = empleados[3];
        if (empleado3 instanceof EmpleadoBaseMasComision) {
            EmpleadoBaseMasComision emp = (EmpleadoBaseMasComision) empleado3;
            emp.establecerSalarioBase(emp.obtenerSalarioBase() * 1.10);
            System.out.println("Salario base aumentado para empleado 4 (10%):");
            System.out.println(emp.toString());
            System.out.printf("ingresos: $%.2f%n", emp.ingresos());
        }
    }
}
