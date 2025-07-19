package com.payroll.Questions;

import javax.swing.*;
import java.util.Arrays;

public class QS1 {
    public static void main(String[] args) {
        int[] integers;

        do{
            var inputs = JOptionPane.showInputDialog("Enter 3 integers (separated by spaces): ");
            var strInputs = inputs.split(" ");
            integers = Arrays.stream(strInputs).mapToInt(Integer::parseInt).toArray();
            if(integers.length != 3){
                JOptionPane.showMessageDialog(null, "Please enter 3 integers");
            }
            else{
                break;
            }
        }while (true);

        var sum = Arrays.stream(integers).sum();
        JOptionPane.showMessageDialog(null, "The sum of the numbers is: " + sum);
    }
}
