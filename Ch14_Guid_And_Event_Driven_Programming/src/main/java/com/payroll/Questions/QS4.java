package com.payroll.Questions;

import javax.swing.*;

public class QS4 {

    public static void main(String[] args) {
        var frame = new Qs4JFrame();
        frame.setVisible(true);
    }

}

class Qs4JFrame extends JFrame {
    public Qs4JFrame() {
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        var textField = new JTextField(15);
        var button = new JButton("Change Title");

        button.addActionListener(_ -> setTitle(textField.getText()));

        JPanel panel = new JPanel();
        panel.add(textField);
        panel.add(button);

        add(panel);
    }
}
