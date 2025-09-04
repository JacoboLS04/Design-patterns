package com.example.solid.isp;

// Ejemplo simple ISP: interfaces separadas
interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class Printer implements Printable {
    public void print() {
        System.out.println("Imprimiendo...");
    }
}

class Scanner implements Scannable {
    public void scan() {
        System.out.println("Escaneando...");
    }
}
