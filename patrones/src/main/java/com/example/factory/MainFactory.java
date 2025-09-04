package com.example.factory;

public class MainFactory {
    public static void main(String[] args) {
        Animal perro = AnimalFactory.crearAnimal("perro");
        Animal gato = AnimalFactory.crearAnimal("gato");
        perro.hablar(); // Imprime: Guau
        gato.hablar(); // Imprime: Miau
    }
}