package com.example;

public class App {

    public static void main(String[] args) {

        System.out.println("---- Variables y Constantes ----");
        VariablesYConstantes.demostrarDeclaracionAsignacion();
        VariablesYConstantes.demostrarConvencionesNombres();
        VariablesYConstantes.demostrarConstantes();

        System.out.println("---- Tipos de Datos ----");
        TiposDatosPrimitivos.demostrarEnteros();
        TiposDatosPrimitivos.demostrarFlotantes();

        System.out.println("---- Conversion de Tipos ----");
        ConversionDeTipos.demostrarCastingImplicito();
        ConversionDeTipos.demostrarCastingExplicito();

        System.out.println("---- Operadores ----");
        Operadores.demostrarAritmeticos();
        Operadores.demostrarLogicos();

        System.out.println("---- Condicionales ----");
        EstructurasCondicionales.ejemploIf();
        EstructurasCondicionales.ejemploIfElse();

        System.out.println("---- Bucles ----");
        EstructurasDeRepeticion.ejemploForClasico();

        System.out.println("---- Metodos ----");
        MetodosEstaticosSimples.ejemploDeclaracionLlamada();

        System.out.println("---- Arreglos ----");
        ArreglosUnidimensionales.recorrerConForClasico();

        System.out.println("---- Strings ----");
        ManipulacionCadenas.demostrarConcatenacion();

        System.out.println("---- Excepciones ----");
        ManejoBasicoExcepciones.ejemploTryCatchDivision();

    }
}
