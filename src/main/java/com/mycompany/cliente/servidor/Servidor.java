package com.mycompany.cliente.servidor;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;

public class Servidor {
    public static void main(String[] args) {
        try {
            //Se crea el socket
            ServerSocket servidor = new ServerSocket(5000);
            Contador contador = new Contador();

            System.out.println("Servidor iniciado en puerto 5000...");
            System.out.println("Esperando conexiones...");

            while (true) {
                //Se espera la conexión del cliente
                Socket cliente = servidor.accept();
                System.out.println("Cliente conectado: " + cliente.getInetAddress());
                
                //Se usan hilos para manejar al cliente que se conectó
                HiloManejaClientes hilo = new HiloManejaClientes(cliente, contador);
                hilo.start();
            }

        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}