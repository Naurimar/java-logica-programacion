package com.example;

public class ManipulacionCadenas {

    public static void demostrarConcatenacion() {

        String nombre = "Juan";
        String saludo = "Hola " + nombre;

        System.out.println(saludo);
    }

    public static void demostrarMetodosUtiles() {

        String texto = "  Programacion Java  ";

        System.out.println(texto.length());
        System.out.println(texto.trim());
        System.out.println(texto.toUpperCase());
        System.out.println(texto.toLowerCase());
        System.out.println(texto.substring(0,5));
    }

    public static void demostrarInmutabilidad() {

        String texto = "Hola";

        texto.concat(" Mundo");

        System.out.println(texto);
    }

    public static void usarStringBuilder() {

        StringBuilder sb = new StringBuilder();

        sb.append("Hola ");
        sb.append("Mundo");

        System.out.println(sb);
    }
}
