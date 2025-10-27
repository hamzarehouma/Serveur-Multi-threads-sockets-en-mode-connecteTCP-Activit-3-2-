package common;
import java.io.Serializable;

public class OperationResult implements Serializable {
    private static final long serialVersionUID = 1L;
    private boolean success;
    private double result;
    private String message;

    public OperationResult(boolean success, double result, String message) {
        this.success = success;
        this.result = result;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public double getResult() { return result; }
    public String getMessage() { return message; }

    public String toString() {
        return "Resultat = " + result + " (" + message + ")";
    }
}
