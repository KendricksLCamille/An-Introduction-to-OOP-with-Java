package com.payroll.Questions;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class QS13 extends QS12 {
    public static void main(String[] args) {
        var output = new OutputBox();
        output.println("Hello World!");
        output.addTextAreaMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                output.println("Clicked on " + e.getX() + ", " + e.getY());
                super.mouseClicked(e);
            }
        });

        output.setVisible(true);
        output.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}
