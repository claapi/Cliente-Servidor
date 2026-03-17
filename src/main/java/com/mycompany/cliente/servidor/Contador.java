package com.mycompany.cliente.servidor;

public class Contador {
    private int valor = 0; //Lo que se va a compartir

    public synchronized int incrementar() { //El synchronized garantiza la seguridad de los hilos
        valor++;                            //Solo un hilo puede entrar a la vez
        return valor;
    }

    public synchronized int obtener() {
        return valor;
    }
}
