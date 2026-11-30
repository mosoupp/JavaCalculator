package com.example.calculatorapp.controller;

import com.example.calculatorapp.model.Calculator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class CalculatorController extends Calculator {

    private final Calculator calculator = new Calculator();

    @FXML
    private Label resultLabel;

    @FXML
    private Label expressionLabel;

    @FXML
    private void handleNumber(ActionEvent event) {
        String buttonText = getText((Button) event.getSource());

        calculator.inputDigit(buttonText);
        updateDisplay();
    }

    @FXML
    private void handleOperator(ActionEvent event) {
        String buttonText = getText((Button) event.getSource());

        calculator.inputOperator(buttonText);
        updateExpression();
    }

    private String getText(Button btn) {
        return btn.getText();
    }

    public void updateDisplay() {
        resultLabel.setText(calculator.getDisplay());
    }

    public void updateExpression() {
        expressionLabel.setText(calculator.getExpression());
    }

    @FXML
    private void calculate(ActionEvent e) {
        calculator.evaluate();
        updateExpression();
        updateDisplay();
    }
}

