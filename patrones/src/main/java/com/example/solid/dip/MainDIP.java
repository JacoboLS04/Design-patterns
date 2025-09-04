package com.example.solid.dip;

public class MainDIP {
    public static void main(String[] args) {
        Engine engine = new ElectricEngine();
        Car car = new Car(engine);
        car.run(); // Imprime: Motor eléctrico encendido
    }
}
