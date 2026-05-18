/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.drawingapplication;

/**
 *
 * @author kaush
 */
import java.awt.*;

public class MyLine extends MyShape {
    public MyLine(Point startPoint, Point endPoint, Paint paint, Stroke stroke) {
        super(startPoint, endPoint, paint, stroke);
    }

    @Override
    public void draw(Graphics2D g2d) {
        g2d.setPaint(paint);
        g2d.setStroke(stroke);
        g2d.drawLine(startPoint.x, startPoint.y, endPoint.x, endPoint.y);
    }
}

