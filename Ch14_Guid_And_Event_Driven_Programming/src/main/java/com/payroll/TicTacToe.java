package com.payroll;

import javax.swing.*;
import java.awt.*;

public class TicTacToe extends JFrame {
    private static final int FRAME_WIDTH = 500;
    private static final int FRAME_HEIGHT = 350;

    public TicTacToe() {
        Container contentPane;
        TicTacToePanel gamePanel;
        JPanel controlPanel;
        JPanel scorePanel;

//set the frame properties
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setTitle("Program Ch14NestedPanels1");
        contentPane = getContentPane();

        contentPane.setLayout(new BorderLayout(10, 0));

        gamePanel = new TicTacToePanel();
        gamePanel.setBorder(BorderFactory.createLoweredBevelBorder());

        controlPanel = new JPanel();
        controlPanel.setLayout(new BorderLayout());

        contentPane.add(gamePanel, BorderLayout.CENTER);
        contentPane.add(controlPanel, BorderLayout.EAST);

        scorePanel = new JPanel();
        scorePanel.setBorder(BorderFactory.createTitledBorder("Scores:"));

        scorePanel.setLayout(new GridLayout(2, 2));
        scorePanel.add(new JLabel("Player 1:"));
        scorePanel.add(new JLabel("0"));
        scorePanel.add(new JLabel("Player 2:"));
        scorePanel.add(new JLabel("0"));
        controlPanel.add(scorePanel, BorderLayout.NORTH);
        controlPanel.add(new JButton("New Game"), BorderLayout.SOUTH);
        //register 'Exit upon closing' as a default close operation
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        var game = new TicTacToe();
        game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        game.setVisible(true);
    }

    public class TicTacToePanel extends JPanel {

    }
}
