package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;

/*
Define an OutputBox class as a subclass of JFrame. The OutputBox class
provides the functionality of System.out (PrintStream) by supporting these
methods:
    public void println(String line)
    public void print(String text)
The OutputBox class contains one JTextArea object. Do not use absolute
positioning. Use the default layout and add a JScrollPane that wraps the
JTextArea object to the content pane.
* */
public class QS12 {
    public static void main(String[] args) {
        OutputBox outputBox = new OutputBox();
        outputBox.setVisible(true);

        // Force scroll bar
        for(int i = 0; i < 100; i++){
            outputBox.println("Hello World! " + i);
        }

        outputBox.print("Hello World! Again");
        outputBox.print("--- Still on same line.");
    }

    protected static class OutputBox extends JFrame {
        JTextArea textArea = new JTextArea();
        final String LineSeparator = System.lineSeparator();

        public OutputBox() {
            setTitle("Output Box");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            var panel = new JScrollPane(textArea);
            textArea.setBackground(Color.PINK);
            add(panel);
        }
        
        public void addTextAreaMouseListener(java.awt.event.MouseListener listener) {
            textArea.addMouseListener(listener);
        }

        public void print(String text) {
            textArea.append(text);
        }

        public void println(String text) {
            textArea.append(text + LineSeparator);
        }
    }
}

