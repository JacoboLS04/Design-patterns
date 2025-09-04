package com.example.solid.lsp;

// Ejemplo simple LSP: Animal y subclases
public class Animal {
    public void makeSound() {
        System.out.println("Algún sonido");
    }
}

class Dog extends Animal {
    public void makeSound() {
        System.out.println("Guau");
    }
}

class Cat extends Animal {
    public void makeSound() {
        System.out.println("Miau");
    }
}
