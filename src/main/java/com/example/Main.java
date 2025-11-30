package com.example;

import com.example.rpc.RPCServer;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) {
        int port = 5000;

        System.out.println("=== Serveur RPC de Calcul ===");
        System.out.println("Démarrage sur le port " + port + "...");

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur prêt. En attente de connexions clients...");
            System.out.println("Méthodes disponibles: addition, soustraction, multiplication, division");
            System.out.println();

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connecté: " + clientSocket.getInetAddress());

                // Traiter chaque requête dans un nouveau thread
                new Thread(new RPCServer(clientSocket)).start();
            }
        } catch (Exception e) {
            System.err.println("Erreur serveur: " + e.getMessage());
            e.printStackTrace();
        }
    }
}