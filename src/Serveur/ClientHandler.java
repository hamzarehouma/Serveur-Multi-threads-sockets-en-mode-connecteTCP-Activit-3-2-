package Serveur;
import common.*;
import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private Socket clientSocket;
    public ClientHandler(Socket socket) { this.clientSocket = socket; }

    @Override
    public void run() {
        try (
                ObjectOutputStream oos = new ObjectOutputStream(clientSocket.getOutputStream());
                ObjectInputStream ois = new ObjectInputStream(clientSocket.getInputStream());
        ) {
            Object obj;
            while ((obj = ois.readObject()) != null) {
                if (obj instanceof CalculatorOperation) {
                    CalculatorOperation op = (CalculatorOperation) obj;
                    OperationResult res = calculate(op);
                    oos.writeObject(res);
                    oos.flush();
                }
            }
        } catch (Exception e) {
            System.out.println("Client déconnecté : " + e.getMessage());
        }
    }

    private synchronized OperationResult calculate(CalculatorOperation op) {
        double a = op.getOperand1(), b = op.getOperand2();
        double res = 0;
        String msg = "OK";
        boolean success = true;

        try {
            switch (op.getOperator()) {
                case "+": res = a + b; break;
                case "-": res = a - b; break;
                case "*": res = a * b; break;
                case "/":
                    if (b == 0) throw new ArithmeticException("Division par zéro");
                    res = a / b; break;
                default:
                    success = false;
                    msg = "Opérateur inconnu";
            }
        } catch (Exception e) {
            success = false;
            msg = e.getMessage();
        }

        // Incrémentation du compteur global (ressource partagée)
        int count = CalculatorServer.globalCounter.incrementAndGet();
        System.out.println("Opération " + op + " = " + res + " | Compteur global = " + count);
        return new OperationResult(success, res, msg);
    }
}
