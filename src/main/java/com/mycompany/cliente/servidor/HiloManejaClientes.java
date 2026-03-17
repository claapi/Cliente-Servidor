package com.mycompany.cliente.servidor;

import java.net.*;
import java.io.*;

class HiloManejaClientes extends Thread {

    private Socket socket; //Socket del cliente

    public HiloManejaClientes(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        System.out.println("Atendiendo cliente en hilo");

        try { //Acciones del cliente
            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            String mensaje = entrada.readLine();
            System.out.println("Cliente dice: " + mensaje);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}