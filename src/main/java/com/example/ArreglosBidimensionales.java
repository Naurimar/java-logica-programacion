package com.example;

public class ArreglosBidimensionales {

    public static void declararCrearMatrices() {

        int[][] matriz = new int[2][2];

        matriz[0][0] = 1;
        matriz[0][1] = 2;
        matriz[1][0] = 3;
        matriz[1][1] = 4;
    }

    public static void recorrerMatriz() {

        int[][] matriz = {{1,2},{3,4}};

        for(int i=0;i<2;i++){

            for(int j=0;j<2;j++){

                System.out.println(matriz[i][j]);

            }
        }
    }
}
