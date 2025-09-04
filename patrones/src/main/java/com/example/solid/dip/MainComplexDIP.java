package com.example.solid.dip;

public class MainComplexDIP {
    public static void main(String[] args) {
        Engine electric = new ElectricEngine();
        Engine gas = new GasEngine();
        HybridCar hybrid = new HybridCar(electric, gas);
        hybrid.run(); // Imprime: Motor eléctrico encendido
        hybrid.runBackup(); // Imprime: Motor de gasolina encendido
    }
}
