package com.example;

public class ConversionDeTipos {

    public static void demostrarCastingImplicito() {

        int numero = 10;
        double resultado = numero;

        System.out.println(resultado);
    }

    public static void demostrarCastingExplicito() {

        double numero = 10.7;
        int resultado = (int) numero;

        System.out.println(resultado);
    }

    public static void demostrarProblemasDePrecision() {

        double numero = 9.99;
        int entero = (int) numero;

        System.out.println("Numero original: " + numero);
        System.out.println("Numero convertido: " + entero);
    }
}
