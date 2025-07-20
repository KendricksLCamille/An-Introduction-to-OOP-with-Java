package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.Random;

public class QS17 {
    public static void main(String[] args) {
        RandomShape randomShape = new RandomShape();
        randomShape.setVisible(true);
    }
}

class RandomShape extends JFrame{
    final int GAP = 10;
    final int MODIFIER = 10;
    enum Shape{Circle, Rectangle, Square}
    Random rand = new Random();


    public RandomShape() {
        setTitle("Random Shape Placer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        var drawPanel = new JPanel();

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER,GAP, GAP));
        Arrays.stream(Shape.values()).forEach(shape -> buttonPanel.add(createButton(shape, drawPanel)));

        var panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(buttonPanel);
        panel.add(drawPanel);

        add(panel);
    }

    JButton createButton(Shape shape, JPanel drawPanel) {
        JButton button = new JButton(shape.name());

        button.addActionListener(e -> {
            var graphic = drawPanel.getGraphics();
            var height = drawPanel.getHeight();
            var width = drawPanel.getWidth();

            switch (shape) {
                case Circle:
                    graphic.setColor(Color.GREEN);
                    var radius = width / GAP;
                    graphic.drawOval(rand.nextInt(width), rand.nextInt(height), radius, radius);
                    break;
                case Rectangle:
                    graphic.setColor(Color.RED);
                    graphic.drawRect(rand.nextInt(width), rand.nextInt(height), width / MODIFIER, height / MODIFIER);
                    break;
                case Square:
                    graphic.setColor(Color.BLUE);
                    var base = width / GAP;
                    graphic.fillRect(rand.nextInt(width), rand.nextInt(height), base, base);
                    break;
            }

        });
        return button;
    }
}