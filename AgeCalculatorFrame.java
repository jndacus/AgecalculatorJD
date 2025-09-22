package edu.jasmined.ageapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;

public class AgeCalculatorFrame extends JFrame implements ActionListener {

    private final JTextField dobField;
    private final JButton calcButton;
    private final JLabel resultLabel;

    public AgeCalculatorFrame() {
        super("Age Calculator");
        
        JLabel prompt = new JLabel("Enter birth date (yyyy-MM-dd):");
        dobField = new JTextField(10);
        dobField.setToolTipText("Example: 1990-07-28");

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputPanel.add(prompt);
        inputPanel.add(dobField);

        calcButton = new JButton("Calculate Age");
        calcButton.addActionListener(this);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(calcButton);
        
        resultLabel = new JLabel("Your age will appear here.");
        JPanel resultPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        resultPanel.setBorder(BorderFactory.createTitledBorder("Result"));
        resultPanel.add(resultLabel);        
        
        JPanel root = new JPanel();
        root.setLayout(new BoxLayout(root, BoxLayout.Y_AXIS));
        root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        root.add(inputPanel);
        root.add(buttonPanel);
        root.add(resultPanel);

        setContentPane(root);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();                 
        setLocationRelativeTo(null); 
    }
    
    public void actionPerformed(ActionEvent e) {
        String text = dobField.getText().trim();
        if (text.isEmpty()) {
            showError("Please enter a birth date in the format yyyy-MM-dd.");
            return;
        }

        try {
            LocalDate dob = LocalDate.parse(text); 
            LocalDate today = LocalDate.now();

            if (dob.isAfter(today)) {
                showError("Birth date cannot be in the future.");
                return;
            }

            Period p = Period.between(dob, today);
            String msg = String.format(
                "You are %d years, %d months, and %d days old.",
                p.getYears(), p.getMonths(), p.getDays()
            );
            resultLabel.setText(msg);

        } catch (DateTimeParseException ex) {
            showError("Invalid date. Use the format yyyy-MM-dd (e.g., 2001-04-09).");
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Input Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}    
    
    
    