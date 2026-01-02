package org.example;

import java.sql.SQLOutput;

public class AreaOfCircle {
    private final double pi = 3.14159;
    private double radius;

    public AreaOfCircle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return pi * radius * radius;
    }

    public static void main(String[] args) {
        AreaOfCircle area = new AreaOfCircle(5.0);
        System.out.println("The area of circle: " + area.getArea());
    }
}
