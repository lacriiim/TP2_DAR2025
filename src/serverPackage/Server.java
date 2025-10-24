package serverPackage;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import clientProcessPackage.ClientProcess;

public class Server {
    public static void main(String[] args) {
        int port = 1234;
        int clientCounter = 0; 

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Le serveur multi-thread est à l'écoute sur le port " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept(); 
                System.out.println("Nouveau client en approche... (Client n°" + clientCounter + ")");

                ClientProcess clientProcess = new ClientProcess(clientSocket, clientCounter);
                clientProcess.start(); 
            }
        } catch (IOException e) {
            System.err.println("Erreur sur le serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
