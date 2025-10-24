package clientProcessPackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientProcess extends Thread {
    private Socket clientSocket;
    private int clientNumber;

    public ClientProcess(Socket socket, int clientNumber) {
        this.clientSocket = socket;
        this.clientNumber = clientNumber;
    }

    @Override
    public void run() {
        try {
            String clientAddress = clientSocket.getRemoteSocketAddress().toString();
            System.out.println("Traitement du client n°" + this.clientNumber + " | Adresse IP: " + clientAddress);

            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            out.println("Bienvenue, vous êtes le client numéro " + this.clientNumber);



        } catch (IOException e) {
            System.err.println("Erreur avec le client n°" + this.clientNumber + ": " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
                System.out.println("Connexion avec le client n°" + this.clientNumber + " terminée.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
