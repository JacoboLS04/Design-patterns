package com.example.solid;

// Principio de Sustitución de Liskov (LSP)
// Las subclases deben poder usarse en lugar de la clase base sin alterar el funcionamiento.
class Animal {
    // Método que puede ser sobrescrito por las subclases
    public void hacerSonido() {
        System.out.println("Algún sonido");
    }
}

// Perro sobrescribe el método para su propio sonido
class Perro extends Animal {
    public void hacerSonido() {
        System.out.println("Guau");
    }
}

// Gato sobrescribe el método para su propio sonido
class Gato extends Animal {
    public void hacerSonido() {
        System.out.println("Miau");
    }
}

// Resultado: Podemos usar Perro y Gato como Animal y el método funciona correctamente.
// Ejemplo de uso en MainLiskovSubstitution.java
