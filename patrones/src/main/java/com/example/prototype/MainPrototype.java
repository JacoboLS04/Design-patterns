package com.example.prototype;

/**
 * Main para probar el ejemplo sencillo de Prototype.
 * Se crea una persona, se clona y se muestra la información de ambas.
 *
 * Paso a paso:
 * 1. Se crea una persona original.
 * 2. Se clona la persona usando el método clone().
 * 3. Se muestra el nombre de ambas personas.
 * 4. Se verifica que son objetos distintos.
 * 5. El resultado muestra cómo el patrón Prototype permite duplicar objetos fácilmente.
 */
public class MainPrototype {
    public static void main(String[] args) {
        // 1. Creamos una persona original
        Persona original = new Persona("Ana");

        // 2. Clonamos la persona
        Persona copia = original.clone();

        // 3. Mostramos el nombre de ambas
        System.out.println("Original: " + original.getNombre()); // Imprime: Ana
        System.out.println("Copia: " + copia.getNombre()); // Imprime: Ana

        // 4. Verificamos que son objetos distintos
        System.out.println(original == copia); // Imprime: false

        // Explicación del resultado:
        // El patrón Prototype permite crear copias independientes de objetos existentes,
        // útil para duplicar configuraciones, plantillas, etc.
    }
}