/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pizzaservingscalculator;
 
/**
 *
 * @author kaushik
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PizzaServingsCalculator extends JFrame {

    public PizzaServingsCalculator() {
        // Setting up the JFrame
        setTitle("Pizza Servings Calculator");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel with GridLayout
        JPanel mainPanel = new JPanel(new GridLayout(4, 1));
        add(mainPanel);

        // Title Label
        JLabel titleLabel = new JLabel("Pizza Servings Calculator", SwingConstants.CENTER);
        titleLabel.setForeground(Color.RED);
        mainPanel.add(titleLabel);

        // Panel for pizza size input
        JPanel sizePanel = new JPanel();
        sizePanel.add(new JLabel("Enter the size of the pizza in inches: "));
        JTextField sizeField = new JTextField(4);
        sizePanel.add(sizeField);
        mainPanel.add(sizePanel);

        // Button to calculate servings
        JButton calculateButton = new JButton("Calculate Servings");
        mainPanel.add(calculateButton);

        // Label to display the result
        JLabel resultLabel = new JLabel("", SwingConstants.CENTER);
        mainPanel.add(resultLabel);

        // Action Listener for the button
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double diameter = Double.parseDouble(sizeField.getText());
                    double radius = diameter / 2;
                    double area = Math.PI * radius * radius;
                    double servings = area / 14.125;  // Average area per serving
                    resultLabel.setText(String.format("Number of servings: %.2f", servings));
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Please enter a valid number!");
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PizzaServingsCalculator().setVisible(true);
        });
    }
}
