package com.example;

import java.util.Scanner;

public class ManejoBasicoExcepciones {

    public static void ejemploTryCatchDivision() {

        try {

            int a = 10;
            int b = 0;

            int resultado = a / b;

            System.out.println(resultado);

        } catch (ArithmeticException e) {

            System.out.println("Error: division por cero");

        }
    }

    public static void ejemploTryCatchInput() {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Ingrese numero: ");
            int numero = sc.nextInt();

        } catch (Exception e) {

            System.out.println("Entrada invalida");

        }
    }

    public static void ejemploBloqueFinally() {

        try {

            int x = 5 / 0;

        } catch (Exception e) {

            System.out.println("Error");

        } finally {

            System.out.println("Finally siempre se ejecuta");

        }
    }
}
