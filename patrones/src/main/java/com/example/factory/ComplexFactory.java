package com.example.factory;

/**
 * Ejemplo avanzado del patrón Factory Method: creación de vehículos con atributos y lógica adicional.
 * Se pueden crear diferentes tipos de vehículos y cada uno tiene su propio comportamiento y atributos.
 */
abstract class Vehicle {
    protected String modelo;
    protected int year;
    public Vehicle(String modelo, int year) {
        this.modelo = modelo;
        this.year = year;
    }
    public abstract void drive();
    public String getInfo() {
        return "Modelo: " + modelo + ", Año: " + year;
    }
}

class Car extends Vehicle {
    private boolean automatico;
    public Car(String modelo, int year, boolean automatico) {
        super(modelo, year);
        this.automatico = automatico;
    }
    public void drive() {
        System.out.println("Conduciendo un coche " + (automatico ? "automático" : "manual") + ". " + getInfo());
    }
}

class Bike extends Vehicle {
    private boolean electrica;
    public Bike(String modelo, int year, boolean electrica) {
        super(modelo, year);
        this.electrica = electrica;
    }
    public void drive() {
        System.out.println("Conduciendo una bicicleta " + (electrica ? "eléctrica" : "normal") + ". " + getInfo());
    }
}

class VehicleFactory {
    /**
     * Crea un vehículo según el tipo y los parámetros dados.
     */
    public static Vehicle createVehicle(String type, String modelo, int year, boolean extra) {
        if ("car".equalsIgnoreCase(type)) {
            return new Car(modelo, year, extra);
        } else if ("bike".equalsIgnoreCase(type)) {
            return new Bike(modelo, year, extra);
        }
        return null;
    }
}
