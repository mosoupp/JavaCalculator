package com.example.calculatorapp.model;

import eu.hansolo.tilesfx.addons.Switch;

public class Calculator {

    private String currentInput = "0";
    private double previousOperand;
    private Operator pendingOperator;
    private String operatorString = "";

    public void inputDigit(String input) {
        if (currentInput.equals("0")) {
            currentInput = input;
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
        return currentInput;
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
}
