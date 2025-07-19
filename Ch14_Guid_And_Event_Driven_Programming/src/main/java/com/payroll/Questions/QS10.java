package com.payroll.Questions;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
/*
* Write an application that draws a circle every time the mouse button is
* clicked. The position where the mouse is clicked will become the center of
* the circle. Set the radius of the circle to 100 pixels.*/
public class QS10 {
    static final int RADIUS = 100;
    static final int WIDTH = 400;
    static final int HEIGHT = 400;

    public static void main(String[] args) {
        var frame = new JFrame();
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        var graphics = frame.getGraphics();

        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                var position = e.getPoint();
                var offset = QS10.RADIUS / 2;
                graphics.drawOval(position.x - offset,  position.y - offset, RADIUS, RADIUS);
                super.mouseClicked(e);
            }
        });


    }
}
