package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {
        int startIn = 0;
        int endIn = Const.NIVELES.indexOf("---\n");
        for (int i = 1; i <= n; i++) {
            startIn = endIn +4;
            endIn = Const.NIVELES.indexOf("---\n", startIn);
        }
        endIn = endIn == -1 ? Const.NIVELES.length() : endIn;
        int idxTitle = Const.NIVELES.indexOf("\n", startIn);
        String titulo = Const.NIVELES.substring(startIn, idxTitle);
        String txtNivel = Const.NIVELES.substring(idxTitle+1, endIn);
        return new Nivel(titulo, txtNivel, n);
    }

    public static int getTotalNiveles(){
        int numNiveles = 0;
        int startIn = 0;
        int endIn = Const.NIVELES.indexOf("---\n");
        boolean masNiveles = true;
        while(masNiveles) {
            startIn = endIn +4;
            endIn = Const.NIVELES.indexOf("---\n", startIn);
            if(endIn == -1){
                masNiveles = false;
            }
            numNiveles++;
        }
        return numNiveles;
    }
}
