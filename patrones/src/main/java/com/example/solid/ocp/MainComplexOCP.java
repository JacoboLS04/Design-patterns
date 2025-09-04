package com.example.solid.ocp;

public class MainComplexOCP {
    public static void main(String[] args) {
        Shape rect = new Rectangle(5, 2);
        System.out.println("Área rectángulo: " + rect.area()); // 10.0
    }
}
