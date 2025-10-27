package common;
import java.io.Serializable;

public class CalculatorOperation implements Serializable {
    private static final long serialVersionUID = 1L;
    private double operand1, operand2;
    private String operator;

    public CalculatorOperation(double operand1, double operand2, String operator) {
        this.operand1 = operand1;
        this.operand2 = operand2;
        this.operator = operator;
    }

    public double getOperand1() { return operand1; }
    public double getOperand2() { return operand2; }
    public String getOperator() { return operator; }

    public String toString() {
        return operand1 + " " + operator + " " + operand2;
    }
}
