package com.payroll;

import javax.swing.*;
import java.awt.*;

public class Ch14FrameSubclass2 extends JFrame {
    private static final int FRAME_WIDTH = 300;
    private static final int FRAME_HEIGHT = 200;
    private static final int FRAME_X_ORIGIN = 150;
    private static final int FRAME_Y_ORIGIN = 250;

    public static void main(String[] args){
        var frame = new Ch14FrameSubclass2();
        frame.setVisible(true);
    }

    public Ch14FrameSubclass2() {
        setTitle("Blue Background JFrame Subclass");
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setLocation(FRAME_X_ORIGIN, FRAME_Y_ORIGIN);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container contentPane = getContentPane();
        contentPane.setBackground(Color.BLUE);
    }
}
