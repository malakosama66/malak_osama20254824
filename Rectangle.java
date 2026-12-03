/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment7q1;

/**
 *
 * @author ahmed
 */
public class Rectangle {
    
    private double length;
    private double width;
    
       public Rectangle() {
        this.length = 0.0;
        this.width = 0.0;
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

       public double calculateArea() {
        return length * width;
    }

        public boolean isSquare() {
        return length == width;
    }

        public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}

