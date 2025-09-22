package edu.jasmined.ageapp;

import javax.swing.SwingUtilities;


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AgeCalculatorFrame().setVisible(true);
        });
    }
}
