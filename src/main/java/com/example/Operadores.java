package com.example;

public class Operadores {

    public static void demostrarAritmeticos() {

        int a = 10;
        int b = 5;

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);
    }

    public static void demostrarIncrementoDecremento() {

        int x = 5;

        System.out.println(++x);
        System.out.println(x++);
        System.out.println(--x);
    }

    public static void demostrarRelacionales() {

        int a = 10;
        int b = 20;

        System.out.println(a > b);
        System.out.println(a < b);
        System.out.println(a == b);
        System.out.println(a != b);
    }

    public static void demostrarLogicos() {

        boolean a = true;
        boolean b = false;

        System.out.println(a && b);
        System.out.println(a || b);
        System.out.println(!a);
    }

    public static void demostrarAsignacionCompuesta() {

        int x = 10;

        x += 5;
        x *= 2;

        System.out.println(x);
    }

    public static void demostrarOperadorTernario() {

        int edad = 18;

        String resultado = (edad >= 18) ? "Mayor de edad" : "Menor de edad";

        System.out.println(resultado);
    }
}