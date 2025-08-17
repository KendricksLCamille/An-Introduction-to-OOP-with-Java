package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;

public class QS25 {
    public static void main(String[] args) {

    }
}

class SimpleCalc extends JFrame {
    final int CELLS_PER_AXIS = 4;
    final int GAPS = 4;
    JTextField inputField = new JTextField();
    GridLayout gridLayout = new GridLayout(CELLS_PER_AXIS, CELLS_PER_AXIS, GAPS, GAPS);
    double accumulator, operand;
    char operator;

    public SimpleCalc() {
        setUpGridLayout();
        setToInitialState();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void setToInitialState(){
        accumulator = 0;
        operand = 0;
        operator = '+';
    }

    void setUpGridLayout() {

    }

    JButton getNumberButton(int value) {
        var button = new JButton(value + "");
        button.addActionListener(e -> {
            var text = inputField.getText();
            text += value;
            inputField.setText(text);
        });
        return button;
    }

    JButton getOperatorButton(char buttonOperator) {
        var button = new JButton(buttonOperator + "");
        var parent = this;
        button.addActionListener(_ -> {
            switch (buttonOperator) {
                case '+':
                    accumulator += operand;
                    break;
                case '-':
                    accumulator -= operand;
                    break;
                case '*':
                    accumulator *= operand;
                    break;
                case '/':
                    if (operand == 0) {
                        JOptionPane.showMessageDialog(this, "Cannot divide by zero. Resetting!");
                        setToInitialState();
                        break;
                    }
                    accumulator /= operand;
                    break;
            }

            try {
                operand = Double.parseDouble(inputField.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(parent, "Can't process. Resetting!");
                setToInitialState();
                return;
            }
            operator = buttonOperator;
        });
        return button;
    }
}


