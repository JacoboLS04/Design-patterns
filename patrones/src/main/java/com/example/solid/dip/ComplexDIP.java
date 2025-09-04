package com.example.solid.dip;

// Ejemplo complejo DIP: varios motores
class GasEngine implements Engine {
    public void start() {
        System.out.println("Motor de gasolina encendido");
    }
}

class HybridCar extends Car {
    private Engine backupEngine;
    public HybridCar(Engine main, Engine backup) {
        super(main);
        this.backupEngine = backup;
    }
    public void runBackup() {
        backupEngine.start();
    }
}
