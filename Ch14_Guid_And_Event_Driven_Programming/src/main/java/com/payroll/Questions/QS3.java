package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;
/*
* Define a JFrame subclass with one pushbutton. When a button is clicked,
* display the message You clicked! using JOptionPane. Closing the frame
* window terminates the program.
* */
public class QS3 {
    public static void main(String[] args) {
        var frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        var button = new Button("Click Me!");
        button.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "You clicked Me!");
        });

        var contentPanel = frame.getContentPane();
        contentPanel.add(button);

        frame.setVisible(true);
    }
}
