package client;
import common.*;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class CalculatorClient {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 5000;

        try (
                Socket socket = new Socket(host, port);
                ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
                Scanner sc = new Scanner(System.in);
        ) {
            System.out.println("Connecté au serveur " + host + ":" + port);
            while (true) {
                System.out.print("Entrez une opération (ex: 4 + 5 ou 'exit') : ");
                String line = sc.nextLine();
                if (line.equalsIgnoreCase("exit")) break;

                String[] p = line.split(" ");
                if (p.length < 3) continue;

                CalculatorOperation op = new CalculatorOperation(
                        Double.parseDouble(p[0]), Double.parseDouble(p[2]), p[1]
                );

                oos.writeObject(op);
                oos.flush();

                OperationResult res = (OperationResult) ois.readObject();
                System.out.println("Réponse serveur : " + res);
            }
        } catch (Exception e) {
            System.out.println("Erreur client : " + e.getMessage());
        }
    }
}
