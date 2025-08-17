package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class QS21 {
    public static void main(String[] args) {
        var taf = new TeachArithmeticFrame();
        taf.setVisible(true);
        taf.setSize(400, 400);
        taf.setResizable(false);
    }
}



class TeachArithmeticFrame extends JFrame {
    Random r = new Random();
    JLabel equationLabel = new JLabel("Equation");
    JTextField resultField = new JTextField();
    JLabel responseLabel = new JLabel("Response");
    JButton okButton = new JButton("OK");
    JButton nextButton = new JButton("Next");
    int expectedResult = 0;

    final int FONT_SIZE = 20;
    final int COL_SIZE = 2;
    public TeachArithmeticFrame() {
        var labelFont = new Font("Arial", Font.BOLD, FONT_SIZE);
        equationLabel.setFont(labelFont);
        resultField.setFont(labelFont);
        resultField.setColumns(COL_SIZE);

        var topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        topPanel.add(equationLabel);
        topPanel.add(resultField);

        nextButton.addActionListener(_ -> setUpQuestion());
        okButton.addActionListener(_ -> {
            int actualResult;
            try{
                actualResult = Integer.parseInt(resultField.getText());
            }
            catch (NumberFormatException e){
                JOptionPane.showMessageDialog(this, "Please enter a number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean result = actualResult == expectedResult;
            if(!result){
                JOptionPane.showMessageDialog(this, "Incorrect result", "Error", JOptionPane.ERROR_MESSAGE);
                responseLabel.setText("Incorrect!!");
                return;
            }
            nextButton.setEnabled(true);
            okButton.setEnabled(false);
            responseLabel.setText("Correct!!");
        });

        var buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.add(nextButton);
        buttonPanel.add(Box.createHorizontalStrut(50));
        buttonPanel.add(okButton);

        var panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(topPanel);
        panel.add(responseLabel);
        panel.add(buttonPanel);
        add(panel);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setUpQuestion();
    }

    record EquationResult(String equation, int result){}
    EquationResult  getEquationResult(){
        int operand1 = r.nextInt(10);
        int operand2 = r.nextInt(10);
        int product = operand1 * operand2;
        String equation = "%d X %d = ".formatted(operand1, operand2);
        return new EquationResult(equation, product);
    }

    void setUpQuestion() {
        var equationResult = getEquationResult();
        equationLabel.setText(equationResult.equation);
        resultField.setText("");
        expectedResult = equationResult.result;
        responseLabel.setText("");
        nextButton.setEnabled(false);
        okButton.setEnabled(true);
    }
}
