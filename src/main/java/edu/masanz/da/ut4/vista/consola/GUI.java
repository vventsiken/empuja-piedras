package edu.masanz.da.ut4.vista.consola;

import java.util.Scanner;


public class GUI {

    private static final Scanner sc = new Scanner(System.in);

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
