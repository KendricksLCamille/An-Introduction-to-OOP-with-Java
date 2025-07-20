package com.payroll.Questions;

import javax.swing.*;
import java.awt.*;

/*
 * Define a subclass of JFrame and name it Ch14MuFrame. Set the subclass so
 * its instances will be 400 pixels wide and 450 pixels high and will have a
 * blue background. The program terminates when the Close box is clicked.
 * */
public class QS2 {

    public static void main(String[] args){
        var frame = new Ch14MuFrame();
        frame.setVisible(true);
    }
}

class Ch14MuFrame extends JFrame {
    public Ch14MuFrame() {
        int WIDTH = 400;
        int HEIGHT = 450;
        setSize(WIDTH, HEIGHT);
        getContentPane().setBackground(Color.BLUE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
