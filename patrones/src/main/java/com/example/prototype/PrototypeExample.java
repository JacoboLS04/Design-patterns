package com.example.prototype;

// Clase principal para probar el patrón Prototype
public class PrototypeExample {
    public static void main(String[] args) {
        // Creamos una persona original
        Persona original = new Persona("Ana");
        // Clonamos la persona
        Persona copia = original.clone();
        // Mostramos el nombre de la copia
        System.out.println("Nombre de la copia: " + copia.getNombre());
    }
}
