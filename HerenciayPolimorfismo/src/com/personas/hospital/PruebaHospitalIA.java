package com.personas.hospital;

public class PruebaHospitalIA {
    public static void main(String[] args) {

        PersonaHospital[] personas = new PersonaHospital[3];

        personas[0] = new Paciente("Carla Gómez", 30);
        personas[1] = new Medico("Dr. Luis Rivera", 45, "Cardiología");
        personas[2] = new Enfermero("María López", 33);

        System.out.println("Personas en el hospital procesadas polimórficamente:\n");

        for (PersonaHospital persona : personas) {
            System.out.println(persona.toString());
            System.out.println("Actividad en hospital: " + persona.actividadHospital());
            System.out.println();
        }

        System.out.println("=== Ejemplo del área Hospital creado con IA ===");
    }
}