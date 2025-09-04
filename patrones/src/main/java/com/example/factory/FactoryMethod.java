package com.example.factory;

// Ejemplo sencillo del patrón Factory Method
// El patrón Factory Method permite crear objetos sin especificar la clase exacta.
abstract class Animal {
    // Método abstracto que será implementado por las subclases
    public abstract void hablar();
}

// Perro implementa el método hablar
class Perro extends Animal {
    public void hablar() {
        System.out.println("Guau");
    }
}

// Gato implementa el método hablar
class Gato extends Animal {
    public void hablar() {
        System.out.println("Miau");
    }
}

// AnimalFactory crea instancias de Animal según el tipo
class AnimalFactory {
    public static Animal crearAnimal(String tipo) {
        if ("perro".equalsIgnoreCase(tipo)) {
            return new Perro();
        } else if ("gato".equalsIgnoreCase(tipo)) {
            return new Gato();
        }
        return null;
    }
}

// Resultado: Podemos crear animales sin conocer la clase concreta.
// Ejemplo de uso en MainFactory.java
