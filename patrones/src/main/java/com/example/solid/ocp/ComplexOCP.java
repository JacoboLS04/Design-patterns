package com.example.solid.ocp;

// Ejemplo complejo OCP: agregamos una nueva figura sin modificar Shape
class Rectangle extends Shape {
    private double width, height;
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    public double area() { return width * height; }
}
