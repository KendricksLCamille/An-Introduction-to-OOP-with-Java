package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.Random;
/*
Write a graphical user interface for the slot machine program in Exercise 32
in Chapter 6. Use three JLabel objects for displaying bells, grapes, and
cherries. Add a button that simulates the motion of pulling down the
handle.

Skipping 15 because it isn't worth the effort.
* */
public class QS14 {
    public static void main(String[] args) {
        var slots = new SlotMachine();
        slots.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        slots.pack();
        slots.setVisible(true);
    }
}

class SlotMachine extends JFrame {

    enum States{ Bells, Grapes, Cherries }


    public SlotMachine() {
        JLabel[] labels = {
                new JLabel(),new JLabel(),new JLabel()
        };
        var random = new Random();

        var slots = new JPanel();
        slots.setLayout(new FlowLayout(FlowLayout.CENTER));
        Arrays.stream(labels).forEach(slots::add);

        JButton slotPullDownButton = new JButton("Pull Down Slot Handle");
        slotPullDownButton.addActionListener(_ -> {
            var values = States.values();
            for (int i = 0; i < values.length; i++) {
                labels[i].setText(values[random.nextInt(0, values.length)].toString());
            }
        });

        var mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(2, 1));
        mainPanel.add(slots);
        mainPanel.add(slotPullDownButton);
        add(mainPanel);
    }
}
