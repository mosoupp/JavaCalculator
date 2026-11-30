package com.example.calculatorapp.model;

public class Calculator {

    private String currentInput = "0";
    private double previousOperand;
    private Operator pendingOperator;
    private String operatorString = "";
    private boolean startNewInput = true;

    public void inputDigit(String input) {
        if (currentInput.equals("0")) {
            currentInput = input;
            startNewInput = false;
            return;
        }
        currentInput += input;
    }

    public void inputOperator(String operator) {
        operatorString = operator;
        switch (operator) {
            case "+" -> pendingOperator = Operator.ADD;
            case "-" -> pendingOperator = Operator.SUBTRACT;
            case "x" -> pendingOperator = Operator.MULTIPLY;
            case "÷" -> pendingOperator = Operator.DIVIDE;
        }
    }

    public String getDisplay() {
        String temp = currentInput;
        if (startNewInput) {
            currentInput = "0";
        }
        return temp;
    }

    public String getExpression() {
        if (operatorString.isEmpty()) {return "";};


        previousOperand = ParseDouble(currentInput);
        String temp = currentInput;
        currentInput = "";
        return temp + " " + operatorString;
    }

    private double ParseDouble(String x) {
        return Double.parseDouble(x);
    }

    public void evaluate() {
        double currentOperand = ParseDouble(currentInput);

        double result = calculate(
                previousOperand,
                currentOperand,
                pendingOperator
        );

        currentInput = Double.toString(result);
    }

    // Calculate where x is the previous operand and y is the current operand
    private double calculate(double x, double y, Operator operator) {
        switch (operator) {
            case ADD -> {
                return x+y;
            }
            case SUBTRACT -> {
                return x-y;
            }
            case MULTIPLY -> {
                return x*y;
            }
            case DIVIDE -> {
                return x/y;
            }
        }
        return 0;
    }
}
