package com.mycompany.cliente.servidor;

import java.net.*;
import java.io.*;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

class HiloManejaClientes extends Thread {

    private Socket socket;     //Creación de variables
    private Contador contador;

    public HiloManejaClientes(Socket socket, Contador contador) {
        this.socket = socket;       //Asignacion de variables
        this.contador = contador;
    }

    @Override
    public void run() {
        System.out.println("Atendiendo cliente en hilo");

        try {
            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            String mensaje;

            while ((mensaje = entrada.readLine()) != null) {
                System.out.println("Cliente dice: " + mensaje);

                if (mensaje.equalsIgnoreCase("INC")) {  //Se hace un ciclo para la interacción del cliente
                    int nuevoValor = contador.incrementar();    //Se incrementa el valor del contador
                    salida.println("Contador actualizado: " + nuevoValor);

                } else if (mensaje.equalsIgnoreCase("GET")) {   //Se obtiene el valor del contador
                    int valorActual = contador.obtener();
                    salida.println("Valor actual del contador: " + valorActual);

                } else if (mensaje.equalsIgnoreCase("SALIR")) { //Se sale del programa
                    salida.println("Conexion cerrada");
                    break;

                } else {
                    salida.println("Comando no valido. Usa INC, GET o SALIR");
                }
            }

            socket.close();
            System.out.println("Cliente desconectado");

        } catch (Exception e) {
            System.out.println("Error al atender cliente: " + e.getMessage());
        }
    }
}