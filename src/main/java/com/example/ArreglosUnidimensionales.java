package com.example;

public class ArreglosUnidimensionales {

    public static void declararCrearInicializar() {

        int[] numeros = {1,2,3,4,5};

        System.out.println(numeros[0]);
    }

    public static void mostrarLongitud() {

        int[] numeros = {1,2,3,4};

        System.out.println(numeros.length);
    }

    public static void recorrerConForClasico() {

        int[] numeros = {10,20,30};

        for(int i=0;i<numeros.length;i++){

            System.out.println(numeros[i]);

        }
    }

    public static void recorrerConForEach() {

        int[] numeros = {5,10,15};

        for(int n : numeros){

            System.out.println(n);

        }
    }
}
