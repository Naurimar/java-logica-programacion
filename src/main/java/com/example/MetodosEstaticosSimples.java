package com.example;

public class MetodosEstaticosSimples {

    public static void ejemploDeclaracionLlamada() {
        System.out.println("Metodo ejecutado");
    }

    public static void ejemploPasoParametros(int a, int b) {

        int suma = a + b;

        System.out.println("Suma: " + suma);
    }

    public static int ejemploRetornoValores(int a, int b) {

        return a + b;
    }

    public static int ejemploSobrecarga(int a, int b) {
        return a + b;
    }

    public static double ejemploSobrecarga(double a, double b) {
        return a + b;
    }
}
