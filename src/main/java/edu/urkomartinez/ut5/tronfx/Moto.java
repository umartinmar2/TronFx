package edu.urkomartinez.ut5.tronfx;

public class Moto {

    private int fila;
    private int columna;
    private char direccion;
    private boolean vivo;

    public Moto() {
        this(0,0,'S',true);
    }

    public Moto(int fila, int columna, char direccion, boolean vivo) {
        this.fila = fila;
        this.columna = columna;
        this.direccion = direccion;
        this.vivo = vivo;
    }

    @Override
    public String toString() {
        return String.format("(%d,%d) %c %b", fila, columna, direccion, vivo);
    }

//    public static void main(String[] args) {
//        Moto moto1 = new Moto();
//        System.out.println(moto1);
//
//        Moto moto2 = new Moto(1,2,'N',true);
//        System.out.println(moto2);
//
//        moto1.avanzar();
//        System.out.println(moto1);
//    }

    public void setPosicion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public void avanzar(){
        switch (direccion){
            case 'N': fila--; break;
            case 'S': fila++; break;
            case 'O': columna--; break;
            case 'E': columna++; break;
        }
    }

    public void matar(){
        vivo = false;
    }


    public int getFila() {
        return fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public int getColumna() {
        return columna;
    }

    public void setColumna(int columna) {
        this.columna = columna;
    }

    public char getDireccion() {
        return direccion;
    }

    public void setDireccion(char direccion) {
        this.direccion = direccion;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }


}
