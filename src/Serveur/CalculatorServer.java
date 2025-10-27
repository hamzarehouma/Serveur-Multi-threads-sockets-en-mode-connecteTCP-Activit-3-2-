package Serveur;
import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;

public class CalculatorServer {
    public static AtomicInteger globalCounter = new AtomicInteger(0);

    public static void main(String[] args) {
        int port = 5000;
        System.out.println("Serveur calculatrice multithread démarré sur le port " + port);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                Socket client = serverSocket.accept();
                System.out.println("Nouveau client connecté : " + client.getInetAddress());
                Thread t = new Thread(new ClientHandler(client));
                t.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

