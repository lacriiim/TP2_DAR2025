package clientPackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public static void main(String[] args) {
        String serverAddress = "localhost"; // Pour le test en local
        int port = 1234;

        try (Socket socket = new Socket(serverAddress, port)) {
            System.out.println("Connecté au serveur.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String serverMessage = in.readLine();
            System.out.println("Message du serveur : " + serverMessage);

        } catch (UnknownHostException e) {
            System.err.println("Hôte inconnu : " + serverAddress);
        } catch (IOException e) {
            System.err.println("Impossible de se connecter au serveur : " + e.getMessage());
        }
        System.out.println("Client déconnecté.");
    }
}
