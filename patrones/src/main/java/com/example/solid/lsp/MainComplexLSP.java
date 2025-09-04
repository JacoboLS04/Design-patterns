package com.example.solid.lsp;

public class MainComplexLSP {
    public static void main(String[] args) {
        Animal ave = new Bird();
        ave.makeSound(); // Imprime: Pío
        // ave.fly(); // No se puede llamar desde Animal, pero sí desde Bird
        Bird b = new Bird();
        b.fly(); // Imprime: El pájaro vuela
    }
}
