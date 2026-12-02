package edu.masanz.da.ut4.vista.consola;

import edu.masanz.da.ut4.conf.Const;

import java.util.Scanner;


public class GUI {

    private static final Scanner sc = new Scanner(System.in);

    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";

    public static void mostrarTitulo() {
        System.out.println("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        System.out.println("Opciones disponibles:");
        System.out.println("    W. Mover arriba");
        System.out.println("    A. Mover izquierda");
        System.out.println("    S. Mover abajo");
        System.out.println("    D. Mover derecha");
        System.out.println("    0. Salir");
    }

    public static void mostrarCasilla(String simbolo) {
        switch (simbolo){
            case "J"->
                    System.out.println("[J]");
            case "P"->
                    System.out.println("[P]");
            case "D"->
                    System.out.println("[D]");
            case "."->
                    System.out.println("[.]");
            case "*"->
                    System.out.println("[*]");
        }
    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {
        System.out.println("Introduce una accion: ");
        String accion = sc.nextLine();
        if (accion == null || accion.isBlank()) {
            return "0";
        } else {
            return accion.trim().toUpperCase();
        }
    }
}
