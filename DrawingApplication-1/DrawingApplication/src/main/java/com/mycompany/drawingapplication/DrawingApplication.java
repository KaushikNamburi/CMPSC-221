/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.drawingapplication;

/**
 *
 * @author kaush
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class DrawingApplication extends JFrame {
    private final JComboBox<String> shapeComboBox;
    private final JButton color1Button, color2Button, undoButton, clearButton;
    private final JCheckBox filledCheckBox, gradientCheckBox, dashedCheckBox;
    private final JSpinner strokeWidthSpinner, dashLengthSpinner;
    private final JLabel statusBar;
    private final DrawPanel drawPanel;
    
    private Color color1 = Color.BLACK, color2 = Color.BLACK;

    public DrawingApplication() {
        super("Java 2D Drawing Application");
        
        // Initialize UI Components
        String[] shapes = {"Line", "Rectangle", "Oval"};
        shapeComboBox = new JComboBox<>(shapes);
        color1Button = new JButton("Color 1");
        color2Button = new JButton("Color 2");
        undoButton = new JButton("Undo");
        clearButton = new JButton("Clear");
        filledCheckBox = new JCheckBox("Filled");
        gradientCheckBox = new JCheckBox("Gradient");
        dashedCheckBox = new JCheckBox("Dashed");
        strokeWidthSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        dashLengthSpinner = new JSpinner(new SpinnerNumberModel(10, 1, 50, 1));
        statusBar = new JLabel("Mouse Position");
        drawPanel = new DrawPanel();
        
        // Setup Control Panel
        JPanel controlPanel = new JPanel();
        controlPanel.add(shapeComboBox);
        controlPanel.add(color1Button);
        controlPanel.add(color2Button);
        controlPanel.add(filledCheckBox);
        controlPanel.add(gradientCheckBox);
        controlPanel.add(dashedCheckBox);
        controlPanel.add(new JLabel("Stroke Width:"));
        controlPanel.add(strokeWidthSpinner);
        controlPanel.add(new JLabel("Dash Length:"));
        controlPanel.add(dashLengthSpinner);
        controlPanel.add(undoButton);
        controlPanel.add(clearButton);
        
        add(controlPanel, BorderLayout.NORTH);
        add(drawPanel, BorderLayout.CENTER);
        add(statusBar, BorderLayout.SOUTH);
        
        // Event Listeners
        color1Button.addActionListener(e -> color1 = JColorChooser.showDialog(this, "Choose First Color", color1));
        color2Button.addActionListener(e -> color2 = JColorChooser.showDialog(this, "Choose Second Color", color2));
        undoButton.addActionListener(e -> drawPanel.undo());
        clearButton.addActionListener(e -> drawPanel.clear());
        
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DrawingApplication::new);
    }
}
