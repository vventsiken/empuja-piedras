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
        //int indice = indiceDe(fila,columna);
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
        return false;
    }

    public void mostrarMapa() {
    }

    public void gestionarAccion(String accion) {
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
