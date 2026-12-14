package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

import java.rmi.server.UnicastRemoteObject;

public class Nivel {

    private String titulo;
    private int numNivel;
    private String nivelInicial;
    private String nivelActual;
    private Personaje personaje;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.numNivel = numNivel;
        this.nivelInicial = nivel;
        this.nivelActual = nivel;
        this.personaje = buscarPersonaje();
        if (this.personaje == null){
            throw new RuntimeException("El nivel no contiene un personaje( " + Const.JUGADOR + ")");
        }
    }

    public Personaje buscarPersonaje() {
        for (int fila = 0; fila < getFilas(); fila++) {
            for (int columna = 0; columna < getColumnas(); columna++) {
                if (Const.JUGADOR.equals(obtenerCasilla(fila,columna))){
                   return new Personaje(fila,columna);
                }
            }
        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {
        if (!contiene(fila, columna)){
            return null;
        }

        int posicion = fila * (getColumnas() + 1) + columna;

        return nivelActual.substring(posicion, posicion + 1);
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
        if (!contiene(fila,columna) || casilla == null || casilla.isEmpty()) {
            return;
        }
        int posicion = fila * (getColumnas() + 1) + columna;
        String inicio = nivelActual.substring(0,posicion);
        String ultimo = nivelActual.substring(posicion +1);
        this.nivelActual = inicio + casilla + ultimo;
    }

    public boolean contiene(int fila, int columna) {

        if (fila >= 0 && fila < getFilas()){
            return true;
        } else  if (columna >= 0 && columna < getColumnas()){
            return true;
        }else {
            return false;
        }
    }

    public int getFilas() {
        if (nivelActual == null || nivelActual.isEmpty()){
            return 0;
        }
        int contador = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n'){
                contador++;
            }
        }
        return contador;
    }


    public int getColumnas() {
        if (nivelActual == null || nivelActual.isEmpty()){
            return 0;
        }
        int salto = 0;
        salto = nivelActual.indexOf('\n');
        return salto >= 0 ? salto : nivelActual.length();
    }

    public boolean estaTerminada() {
        return nivelActual != null && !nivelActual.contains(Const.PIEDRA);
    }

    public boolean mover(String accion) {
        if (accion == null || estaTerminada() || personaje == null){
            return false;
        }

        int movimientoFila = 0;
        int movimientoColumna = 0;

        switch (accion){
            case "W" -> movimientoFila = -1;
            case "A" -> movimientoColumna = -1;
            case "S" -> movimientoFila = 1;
            case "D" -> movimientoColumna = 1;
        }

        int filaActual = personaje.getFila();
        int columnaActual = personaje.getColumna();
        int filaSiguiente = filaActual + movimientoFila;
        int columnaSiguiente = columnaActual + movimientoColumna;

        if (!contiene(filaSiguiente,columnaSiguiente)){
            return false;
        }

        String casillaSiguiente = obtenerCasilla(filaSiguiente, columnaSiguiente);
        if (Const.LIBRE.equals(casillaSiguiente)){
            modificarCasilla(filaActual,columnaActual,Const.LIBRE);
            modificarCasilla(filaSiguiente,columnaSiguiente,Const.JUGADOR);

            personaje.setFila(filaSiguiente);
            personaje.setColumna(columnaSiguiente);
            return true;
        }

        if (Const.PIEDRA.equals(casillaSiguiente)){
            int filaSiguientePiedra = filaSiguiente + movimientoFila;
            int columnaSiguientePiedra = columnaSiguiente + movimientoColumna;

            if (!contiene(filaSiguientePiedra, columnaSiguientePiedra)){
                return false;
            }

            String casillaSiguientePiedra = obtenerCasilla(filaSiguientePiedra,columnaSiguientePiedra);

            if (Const.LIBRE.equals(casillaSiguientePiedra)){
                modificarCasilla(filaSiguiente,columnaSiguiente,Const.JUGADOR);
                modificarCasilla(filaSiguientePiedra,columnaSiguientePiedra,Const.PIEDRA);
                modificarCasilla(filaActual,columnaActual,Const.LIBRE);

                personaje.setColumna(columnaSiguiente);
                personaje.setFila(filaSiguiente);
                return true;

            } else if (Const.DESTINO.equals(casillaSiguientePiedra)){
                modificarCasilla(filaSiguientePiedra,columnaSiguientePiedra,Const.COLOCADA);
                modificarCasilla(filaSiguiente,columnaSiguiente,Const.JUGADOR);
                modificarCasilla(filaActual,columnaActual,Const.LIBRE);

                personaje.setFila(filaSiguiente);
                personaje.setColumna(columnaSiguiente);
                return true;
            }
        }
        return false;
    }

    public void mostrarMapa() {
        GUI.nuevaLinea();
        int filas = getFilas();
        int columnas = getColumnas();
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                GUI.mostrarCasilla(obtenerCasilla(f,c));
            }
            GUI.nuevaLinea();
        }
    }

    public void gestionarAccion(String accion) {
        if (accion == null || "0".equals(accion)){
            return;
        }
        if ("W".equals(accion) || "A".equals(accion) || "S".equals(accion) || "D".equals(accion)){
            if (mover(accion)){
                GUI.mostrarMensaje("Te has desplazado a la fila " + personaje.getFila()
                        + ", columna " + personaje.getColumna() + ".");
            }else {
                GUI.mostrarMensaje("Acción no válida.");
            }
        }

    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
        this.nivelActual = this.nivelInicial;
        this.personaje = buscarPersonaje();
    }

    public void siguienteNivel() {
    }

    public int getNumNivel() {return numNivel;}

    public String getNivelInicial() {return nivelInicial;}
}
