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

public abstract class MyShape {
    protected Point startPoint, endPoint;
    protected Paint paint;
    protected Stroke stroke;

    public MyShape(Point startPoint, Point endPoint, Paint paint, Stroke stroke) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.paint = paint;
        this.stroke = stroke;
    }

    public void setEndPoint(Point endPoint) {
        this.endPoint = endPoint;
    }

    public abstract void draw(Graphics2D g2d);
}

