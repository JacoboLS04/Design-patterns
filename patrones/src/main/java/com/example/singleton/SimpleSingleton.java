package com.example.singleton;

// Ejemplo sencillo del patrón Singleton
// El patrón Singleton asegura que solo exista una instancia de la clase.
public class SimpleSingleton {
    // Variable estática para guardar la única instancia
    private static SimpleSingleton instancia;

    // Constructor privado para evitar instanciación externa
    private SimpleSingleton() {}

    // Método para obtener la instancia única
    public static SimpleSingleton getInstancia() {
        if (instancia == null) {
            instancia = new SimpleSingleton();
        }
        return instancia;
    }

    // Método de ejemplo
    public void saludar() {
        System.out.println("Hola, soy un Singleton!");
    }
}

// Resultado: Siempre se obtiene la misma instancia.
// Ejemplo de uso en MainSingleton.java
