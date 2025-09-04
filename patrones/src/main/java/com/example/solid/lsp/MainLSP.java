package com.example.solid.lsp;

public class MainLSP {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        a1.makeSound(); // Imprime: Guau
        a2.makeSound(); // Imprime: Miau
    }
}
