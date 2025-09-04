package com.example.solid;

// Principio de Segregación de Interfaces (ISP)
// Las interfaces deben ser específicas y no obligar a implementar métodos que no se usan.
interface Imprimible {
    void imprimir();
}

interface Escaneable {
    void escanear();
}

// Impresora solo implementa lo que necesita
class Impresora implements Imprimible {
    public void imprimir() {
        System.out.println("Imprimiendo...");
    }
}

// Escaner solo implementa lo que necesita
class Escaner implements Escaneable {
    public void escanear() {
        System.out.println("Escaneando...");
    }
}

// Resultado: Cada clase implementa solo lo que necesita, sin métodos extra.
// Ejemplo de uso en MainInterfaceSegregation.java
