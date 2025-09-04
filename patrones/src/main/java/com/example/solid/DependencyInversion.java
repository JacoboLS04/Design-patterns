package com.example.solid;

// Principio de Inversión de Dependencias (DIP)
// Las clases deben depender de abstracciones y no de implementaciones concretas.
interface Motor {
    void encender();
}

// MotorElectrico implementa la abstracción Motor
class MotorElectrico implements Motor {
    public void encender() {
        System.out.println("Motor eléctrico encendido");
    }
}

// Coche depende de la abstracción Motor, no de una clase concreta
class Coche {
    private Motor motor;
    // Recibe cualquier motor que implemente la interfaz
    public Coche(Motor motor) {
        this.motor = motor;
    }
    public void arrancar() {
        motor.encender();
    }
}

// Resultado: Podemos cambiar el tipo de motor sin modificar la clase Coche.
// Ejemplo de uso en MainDependencyInversion.java
