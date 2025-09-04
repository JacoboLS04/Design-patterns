package com.example.solid;

// Principio de Abierto/Cerrado (OCP)
// Las clases deben estar abiertas para extensión y cerradas para modificación.
// Aquí, la clase abstracta OpenClosed define un método para calcular el área.
public abstract class OpenClosed {
    // Método abstracto que será implementado por las subclases
    public abstract double calcularArea();
}

// Circulo extiende OpenClosed y define cómo calcular su área
class Circulo extends OpenClosed {
    private double radio;
    // Constructor recibe el radio
    public Circulo(double radio) { this.radio = radio; }
    // Implementación específica para círculo
    public double calcularArea() { return Math.PI * radio * radio; }
}

// Cuadrado extiende OpenClosed y define cómo calcular su área
class Cuadrado extends OpenClosed {
    private double lado;
    // Constructor recibe el lado
    public Cuadrado(double lado) { this.lado = lado; }
    // Implementación específica para cuadrado
    public double calcularArea() { return lado * lado; }
}

// Resultado: Podemos agregar nuevas figuras sin modificar OpenClosed, solo extendiendo la clase.
// Ejemplo de uso en MainOpenClosed.java
