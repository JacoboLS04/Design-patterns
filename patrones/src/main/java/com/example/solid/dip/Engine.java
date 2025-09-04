package com.example.solid.dip;

// Ejemplo simple DIP: abstracción Motor
interface Engine {
    void start();
}

class ElectricEngine implements Engine {
    public void start() {
        System.out.println("Motor eléctrico encendido");
    }
}

class Car {
    private Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }
    
    public void run() {
        engine.start();
    }
}
