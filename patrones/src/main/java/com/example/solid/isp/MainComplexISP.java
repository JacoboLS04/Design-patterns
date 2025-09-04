package com.example.solid.isp;

public class MainComplexISP {
    public static void main(String[] args) {
        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        mfp.print(); // Imprime: Imprimiendo multifunción...
        mfp.scan(); // Imprime: Escaneando multifunción...
        mfp.fax(); // Imprime: Enviando fax...
    }
}
