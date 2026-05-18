/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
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
class DrawPanel extends JPanel {
    private final ArrayList<MyShape> shapes = new ArrayList<>();
    private MyShape currentShape = null;

    public DrawPanel() {
        // Mouse Events for Drawing
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // Capture shape properties from UI
                int shapeType = ((JComboBox<String>) getParent().getComponent(0)).getSelectedIndex();
                boolean filled = ((JCheckBox) getParent().getComponent(3)).isSelected();
                boolean gradient = ((JCheckBox) getParent().getComponent(4)).isSelected();
                boolean dashed = ((JCheckBox) getParent().getComponent(5)).isSelected();
                float strokeWidth = ((Number) ((JSpinner) getParent().getComponent(7)).getValue()).floatValue();
                float dashLength = ((Number) ((JSpinner) getParent().getComponent(9)).getValue()).floatValue();
                float[] dashArray = dashed ? new float[]{dashLength} : null;
                
                Paint paint = gradient ? new GradientPaint(0, 0, Color.BLACK, 50, 50, Color.BLACK, true) : Color.BLACK;
                Stroke stroke = new BasicStroke(strokeWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 10, dashArray, 0);
                
                switch (shapeType) {
                    case 0 -> currentShape = new MyLine(e.getPoint(), e.getPoint(), paint, stroke);
                    case 1 -> currentShape = new MyRectangle(e.getPoint(), e.getPoint(), paint, stroke, filled);
                    case 2 -> currentShape = new MyOval(e.getPoint(), e.getPoint(), paint, stroke, filled);
                }
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                if (currentShape != null) {
                    currentShape.setEndPoint(e.getPoint());
                    shapes.add(currentShape);
                    currentShape = null;
                    repaint();
                }
            }
        });
        
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (currentShape != null) {
                    currentShape.setEndPoint(e.getPoint());
                    repaint();
                }
            }
        });
    }
    
    public void undo() {
        if (!shapes.isEmpty()) {
            shapes.remove(shapes.size() - 1);
            repaint();
        }
    }
    
    public void clear() {
        shapes.clear();
        repaint();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        for (MyShape shape : shapes) {
            shape.draw(g2d);
        }
        if (currentShape != null) {
            currentShape.draw(g2d);
        }
    }
}

