package com.mycompany.cliente.servidor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.io.IOException;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Conectado al servidor");

            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            Scanner scanner = new Scanner(System.in);
            String comando;

            while (true) {
                System.out.print("Ingresa comando (INC / GET / SALIR): ");
                comando = scanner.nextLine();

                salida.println(comando);

                String respuesta = entrada.readLine();
                System.out.println("Servidor: " + respuesta);

                if (comando.equalsIgnoreCase("SALIR")) {
                    break;
                }
            }

            socket.close();
            System.out.println("Conexion terminada");

        } catch (UnknownHostException e) {
            System.out.println("Host desconocido");
        } catch (IOException e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }
    }
}
