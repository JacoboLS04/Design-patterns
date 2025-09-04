package com.example.prototype;

// Ejemplo sencillo del patrón Prototype
// El patrón Prototype permite crear copias de objetos existentes de forma sencilla.
public class Persona implements Cloneable {
    // 1. Definimos un atributo para el nombre
    private String nombre;

    // 2. El constructor inicializa el nombre de la persona
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    // 3. Método para obtener el nombre
    public String getNombre() {
        return nombre;
    }

    // 4. Método clone: crea una copia del objeto actual
    // Usamos super.clone() que hace una copia superficial del objeto
    // Si la clase no implementa Cloneable, lanza una excepción
    public Persona clone() {
        try {
            // Creamos y devolvemos una copia de este objeto
            return (Persona) super.clone();
        } catch (CloneNotSupportedException e) {
            // Si ocurre un error, devolvemos null
            return null;
        }
    }
}

// Resultado: Podemos crear una persona y luego clonar esa persona para obtener una copia igual.
// Ejemplo de uso en MainPrototype.java
