package com.mycompany.cliente.servidor;

import java.io.*;
import java.net.*;

public class Cliente {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Conectado al servidor");
            
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
            salida.println("Hola servidor");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
