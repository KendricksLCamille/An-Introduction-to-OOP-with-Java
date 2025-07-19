package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;

public class QS6 {
    public static void main(String[] args) {
        var qs6 = new Qs6JFrame();
        qs6.setVisible(true);

    }
}

class Qs6JFrame extends JFrame {

    boolean isOn = true;
    public Qs6JFrame() {
        var button = new JButton("On");
        button.setBackground(Color.WHITE);
        button.addActionListener(e -> {
            isOn = !isOn;
            button.setText(isOn ? "On" : "Off");
            button.setBackground(isOn ? Color.WHITE : Color.YELLOW);
        });
        var panel = new JPanel();
        panel.setLayout(new FlowLayout());
        panel.add(button);
        add(panel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}