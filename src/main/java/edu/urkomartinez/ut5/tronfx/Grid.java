package edu.urkomartinez.ut5.tronfx;

import static edu.urkomartinez.ut5.tronfx.Conf.*;

public class Grid {
    private char[][] matriz;
    private Moto moto1;
    private Moto moto2;


    public Grid(){
        matriz = new char[TAM_TABLERO][TAM_TABLERO];
        moto1 = new Moto();
        moto2 = new Moto();
        inicializar();
    }

    public void inicializar() {
        resetearMatriz();
        inicializarJugadores();
        orientarJugadores();
    }

    private void orientarJugadores() {
        orientar(moto1);
        orientar(moto2);
    }

    private void orientar(Moto moto) {
        int dx = Math.abs(TAM_TABLERO/2 - moto.getColumna());
        int dy = Math.abs(TAM_TABLERO/2 - moto.getFila());
        if(dx >= dy){//oeste o este - horizontal
            if (TAM_TABLERO/2 - moto.getColumna() >= 0){
                moto.setDireccion('E');
            }else{
                moto.setDireccion('O');
            }
        }else{ // norte o sur - vertical
            if (TAM_TABLERO/2 - moto.getFila() >= 0){
                moto.setDireccion('S');
            }else{
                moto.setDireccion('N');
            }
        }

    }

    private void resetearMatriz() {
        for (int i = 0; i < matriz.length ; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                if (j==0 || j == matriz[0].length-1 || i==0 | i== matriz.length-1){
                    matriz[i][j] = PARED;
                }else{
                    matriz[i][j] = VACIO;
                }
            }
        }
    }

    private void inicializarJugadores() {
        boolean b = true;
        while (b){
            posicionarMoto(moto1);
            posicionarMoto(moto2);
            if (moto1.getFila()!=moto2.getFila() || moto1.getColumna()!=moto2.getColumna()){
             b=false;
            }
        }
        matriz[moto1.getFila()][moto1.getColumna()] = MOTO1;
        matriz[moto2.getFila()][moto2.getColumna()] = MOTO2;
    }

    private void posicionarMoto(Moto moto) {
        int fila = (int) (Math.random()*TAM_TABLERO);
        int columna = (int) (Math.random()*TAM_TABLERO);
        if (matriz[fila][columna] == PARED){
            posicionarMoto(moto);
        }else{
            moto.setPosicion(fila,columna);
        }
    }

    public void pintarMatriz(){
        for (int i = 0; i < matriz.length ; i++) {
            for (int j = 0; j <matriz[0].length ; j++) {
                System.out.printf("%c ",matriz[i][j]);
            }
            System.out.println();
        }
        System.out.println(moto1);
        System.out.println(moto2);
    }

    public void avanzarMotos(){
        moto1.avanzar();
        moto2.avanzar();
        motoChoca(moto1);
        motoChoca(moto2);
    }

    private void motoChoca(Moto moto) {
        if (matriz[moto.getFila()][moto.getColumna()]==PARED){
            moto.setVivo(false);
            matriz[moto.getFila()][moto.getColumna()]=MUERTO;
        }
        if (moto1.getFila() == moto2.getFila() && moto1.getColumna() == moto2.getColumna()){
            moto.setVivo(false);
            matriz[moto.getFila()][moto.getColumna()]=MUERTEMUTUA;
        }

    }

    public static void main(String[] args) {
        Grid grid = new Grid();
        grid.pintarMatriz();
    }

}
