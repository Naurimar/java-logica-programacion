package com.example;

public class VariablesYConstantes {

    public static void demostrarDeclaracionAsignacion() {
        int edad = 20;
        double altura = 1.75;
        String nombre = "Ana";

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura);
    }

    public static void demostrarConvencionesNombres() {
        String nombreCompleto = "Juan Perez";
        int numeroTelefono = 123456;

        System.out.println(nombreCompleto);
        System.out.println(numeroTelefono);
    }

    public static void demostrarConstantes() {
        final double PI = 3.1416;
        final int DIAS_SEMANA = 7;

        System.out.println("PI: " + PI);
        System.out.println("Dias semana: " + DIAS_SEMANA);
    }
}
