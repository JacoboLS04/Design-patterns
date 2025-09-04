package com.example.solid.isp;

// Ejemplo complejo ISP: dispositivo multifunción
interface Faxable {
    void fax();
}

class MultiFunctionPrinter implements Printable, Scannable, Faxable {
    public void print() {
        System.out.println("Imprimiendo multifunción...");
    }
    public void scan() {
        System.out.println("Escaneando multifunción...");
    }
    public void fax() {
        System.out.println("Enviando fax...");
    }
}
