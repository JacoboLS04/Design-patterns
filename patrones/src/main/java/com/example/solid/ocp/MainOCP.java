package com.example.solid.ocp;

public class MainOCP {
    public static void main(String[] args) {
        Shape s1 = new Circle(3);
        Shape s2 = new Square(4);
        System.out.println("Área círculo: " + s1.area()); // 28.27...
        System.out.println("Área cuadrado: " + s2.area()); // 16.0
    }
}
