package com.example;

import java.util.Scanner;

public class EntradaDeDatos {

    public static void leerVariosTipos() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero entero: ");
        int numero = sc.nextInt();

        System.out.print("Ingrese un decimal: ");
        double decimal = sc.nextDouble();

        sc.nextLine();

        System.out.print("Ingrese una palabra: ");
        String palabra = sc.next();

        sc.nextLine();

        System.out.print("Ingrese una linea completa: ");
        String linea = sc.nextLine();

        System.out.println(numero);
        System.out.println(decimal);
        System.out.println(palabra);
        System.out.println(linea);
    }

    public static void manejarSaltoLineaPendiente() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Numero: ");
        int num = sc.nextInt();

        sc.nextLine();

        System.out.print("Texto: ");
        String texto = sc.nextLine();

        System.out.println(num + " " + texto);
    }
}