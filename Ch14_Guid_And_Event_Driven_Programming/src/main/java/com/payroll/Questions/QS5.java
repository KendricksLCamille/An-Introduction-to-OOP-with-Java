package com.payroll.Questions;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class QS5 {
    public static void main(String[] args) {
        var frame = new Qs5JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class Qs5JFrame extends JFrame {
    public Qs5JFrame() {
        var frame = this;
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1 && e.getClickCount() == 2) {
                    System.exit(0);
                }
            }
        });
    }
}
