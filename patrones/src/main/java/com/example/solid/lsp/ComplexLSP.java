package com.example.solid.lsp;

// Ejemplo complejo LSP: subclase que respeta el contrato
class Bird extends Animal {
    public void makeSound() {
        System.out.println("Pío");
    }
    public void fly() {
        System.out.println("El pájaro vuela");
    }
}
