package com.example;

public class EstructurasDeRepeticion {

    public static void ejemploWhile() {

        int i = 1;

        while (i <= 5) {
            System.out.println(i);
            i++;
        }
    }

    public static void ejemploDoWhile() {

        int i = 1;

        do {
            System.out.println(i);
            i++;
        } while (i <= 5);
    }

    public static void ejemploForClasico() {

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }

    public static void ejemploForAnidado() {

        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= 3; j++) {
                System.out.println(i + " " + j);
            }

        }
    }

    public static void ejemploBreakContinue() {

        for (int i = 1; i <= 5; i++) {

            if (i == 3) {
                continue;
            }

            System.out.println(i);
        }
    }
}