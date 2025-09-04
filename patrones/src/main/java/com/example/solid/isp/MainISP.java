package com.example.solid.isp;

public class MainISP {
    public static void main(String[] args) {
        Printable printer = new Printer();
        Scannable scanner = new Scanner();
        printer.print(); // Imprime: Imprimiendo...
        scanner.scan(); // Imprime: Escaneando...
    }
}
