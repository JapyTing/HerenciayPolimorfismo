package com.personas.universitario;

public class PruebaUniversidad {
    public static void main(String[] args) {

        Universitario[] personas = new Universitario[4];

        personas[0] = new EstudianteMatriculado("Laura", "García", "U1001", "Ingeniería");
        personas[1] = new EstudianteADistancia("Carlos", "López", "U1002", "Derecho");
        personas[2] = new Profesor("María", "Ramírez", "U2001", 18500.00, "Matemáticas");
        personas[3] = new EmpleadoDeBase("José", "Torres", "U2002", 10500.00);

        System.out.println("Personas en la Universidad (procesadas polimórficamente):\n");

        for (Universitario u : personas) {
            System.out.println(u.toString());
            System.out.println("Actividad principal: " + u.actividadPrincipal());
            System.out.println();
        }
    }
}