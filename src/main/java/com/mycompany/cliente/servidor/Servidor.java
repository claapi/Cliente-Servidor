package com.mycompany.cliente.servidor;

import java.net.*;
import java.io.*;

public class Servidor {
    public static void main(String[] args) {
        try {
            ServerSocket servidor = new ServerSocket(5000);
            System.out.println("Esperando conexión...");

            while (true) {
                Socket cliente = servidor.accept();

                HiloManejaClientes hilo = new HiloManejaClientes(cliente);
                hilo.start();
            }                 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
