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
        mostrarMensaje("Opciones disponibles:");
        mostrarMensaje("    W. Mover arriba");
        mostrarMensaje("    A. Mover izquierda");
        mostrarMensaje("    S. Mover abajo");
        mostrarMensaje("    D. Mover derecha");
        mostrarMensaje("    0. Salir");
    }

    public static void mostrarCasilla(String simbolo) {
        switch (simbolo){
            case Const.JUGADOR->
                    mostrarMensaje("[" + GUI.CIAN + "J" + GUI.RESET + "]");
            case Const.PIEDRA->
                    mostrarMensaje("[" + GUI.MAGENTA+ "P" + GUI.RESET + "]");
            case Const.DESTINO->
                    mostrarMensaje("[" + GUI.ROJO + "D" + GUI.RESET + "]");
            case Const.LIBRE->
                    mostrarMensaje("[.]");
            case Const.COLOCADA->
                    mostrarMensaje("[" + GUI.VERDE + "*" + GUI.RESET + "]");
        }
    }

    public static void nuevaLinea() {
        mostrarMensaje("");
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
