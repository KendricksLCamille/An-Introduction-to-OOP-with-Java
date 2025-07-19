package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class QS9 {
    public static void main(String[] args) {
        var frame = new Qs9JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class Qs9JFrame extends JFrame {
    public Qs9JFrame() {
        String[] nameStream = new String[]{"Single","Double", "Triple", "Home-Run"};

        var list = new ArrayList<InputPanel>();
        for (int i = 0; i < nameStream.length; i++) {
            list.add(new InputPanel(nameStream[i], i + 1));
        }
        var button = new JButton("Compute");
        var outputLabel = new JLabel();
        button.addActionListener(_ -> {
            var timesAtBatSum = list.stream().map(InputPanel::getTimesAtBat).mapToInt(Integer::intValue).sum();
            var basesCaptured = list.stream().map(InputPanel::getBasesCaptured).mapToInt(Integer::intValue).sum();

            if(timesAtBatSum == 0) {
                outputLabel.setText("Slugging Percentage: 0");
            }
            else {
                var sluggingPercentage = basesCaptured / timesAtBatSum;
                outputLabel.setText("Slugging Percentage: " + sluggingPercentage);
            }
        });

        var panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        list.forEach(panel::add);
        panel.add(button);
        panel.add(outputLabel);
        add(panel);
    }
}

class InputPanel extends JPanel {
    final int basesCaptured;
    final String title;
    JTextField timesAtBatInput;

    public InputPanel(String title, int basesCaptured) {
        this.basesCaptured = basesCaptured;
        this.title = title;

        setLayout(new FlowLayout(FlowLayout.CENTER));
        setBorder(BorderFactory.createTitledBorder(title));

        var label = new JLabel(title);
        add(label);
        timesAtBatInput = new JTextField();
        timesAtBatInput.setColumns(10);
        add(timesAtBatInput);
    }

    public int getTimesAtBat() {
        try {
            return Integer.parseInt(timesAtBatInput.getText());
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter a number for " + title);
            return 0;
        }
    }

    public int getBasesCaptured() {
        return getTimesAtBat() * basesCaptured;
    }
}