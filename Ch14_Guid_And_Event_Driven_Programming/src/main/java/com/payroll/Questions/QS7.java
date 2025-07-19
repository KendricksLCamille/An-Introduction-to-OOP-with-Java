package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;
import java.util.stream.Stream;

public class QS7 {
    public static void main(String[] args) {
        var qs7Jframe = new Qs7JFrame();
        qs7Jframe.setVisible(true);
        qs7Jframe.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}

class Qs7JFrame extends JFrame {
    public Qs7JFrame() {
        int SPACING = 10;
        var panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        Stream<String> year = Stream.of("Senior", "Junior", "Sophomore", "Freshman");
        Stream<JButton> buttons = year.map(JButton::new);
        buttons.forEach(button -> {
            button.addActionListener(e -> {
                JOptionPane.showMessageDialog(panel, "Clicked " + button.getText());
            });
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(Box.createVerticalStrut(SPACING));
            panel.add(button);
        });
        add(panel);
    }
}