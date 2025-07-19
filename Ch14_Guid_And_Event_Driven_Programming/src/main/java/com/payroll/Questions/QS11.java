package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.stream.Stream;

/*
* Using the frame layout shown, write a program that displays N prime
* numbers, where N is a value entered in the text field. A prime number is an
* integer greater than 1 and divisible by only itself and 1.
* */
public class QS11 {
    public static void main(String[] args) {
        int WIDTH = 200;
        int HEIGHT = 200;
        int GAP = 5;

        var jframe = new JFrame();
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jframe.setSize(WIDTH, HEIGHT);

        var listOfPrimes = new ArrayList<>(Stream.of(2, 3, 5, 7, 9, 11).toList());
        var list = new JList<Integer>();
        JScrollPane scrollPane = new JScrollPane(list);
        list.setListData(listOfPrimes.toArray(Integer[]::new));


        var textField = new JTextField();
        textField.setColumns(20);
        textField.setText(listOfPrimes.size() + "");

        var button = new JButton("Generate");
        button.addActionListener(_ -> {
            var strUserInput = textField.getText();
            int intUserInput;
            try{
                intUserInput = Integer.parseInt(strUserInput);
            }
            catch(NumberFormatException error){
                JOptionPane.showMessageDialog(jframe, "Please enter a number", "Error", JOptionPane.ERROR_MESSAGE);
                textField.setText(listOfPrimes.size() + "");
                return;
            }

            GetPrimes(listOfPrimes, intUserInput);
            var primesToShow = listOfPrimes.stream().limit(intUserInput);
            list.setListData(primesToShow.toArray(Integer[]::new));
            list.setVisible(true);
            list.repaint();
        });

        var horizontalJPanel = new JPanel();
        horizontalJPanel.setLayout(new FlowLayout(FlowLayout.CENTER, GAP, GAP));
        horizontalJPanel.add(textField);
        horizontalJPanel.add(button);

        var mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(horizontalJPanel);
        mainPanel.add(scrollPane);

        jframe.add(mainPanel);
        jframe.setVisible(true);
    }

    static void GetPrimes(ArrayList<Integer> primes, int max) {
        var currentNumberOfPrimes = primes.size();
        if (max <= currentNumberOfPrimes) {
            return;
        }
        var currentLargestPrime = primes.get(currentNumberOfPrimes - 1);
        var offset = 2;
        var nextNumberToCheck = currentLargestPrime + offset;


        for(int start = nextNumberToCheck; start < Integer.MAX_VALUE; start += offset) {
            boolean isPrime = true;
            for(int i = 3; i < start && isPrime; i += offset) {
                isPrime = start % i != 0;
            }
            if(isPrime) {
                primes.add(start);
            }

            if(primes.size() >= max) break;
        }
    }
}
