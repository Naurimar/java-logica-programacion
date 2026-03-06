package com.example;

public class TiposDeDatosPrimitivos {

    public static void demostrarEnteros() {

        byte b = 10;
        short s = 200;
        int i = 1000;
        long l = 100000;

        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(l);
    }

    public static void demostrarFlotantes() {

        float f = 5.5f;
        double d = 10.55;

        System.out.println(f);
        System.out.println(d);
    }

    public static void demostrarCaracteres() {

        char letra = 'A';

        System.out.println(letra);
    }

    public static void demostrarBooleanos() {

        boolean activo = true;

        System.out.println(activo);
    }

    public static void demostrarValoresPorDefecto() {

        int numero = 0;
        boolean estado = false;
        char letra = '\u0000';

        System.out.println(numero);
        System.out.println(estado);
        System.out.println(letra);
    }
}
