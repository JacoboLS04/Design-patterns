package com.example.builder;

/**
 * Main para probar el ejemplo sencillo de Builder.
 * Se crea una persona usando el patrón Builder.
 *
 * Paso a paso:
 * 1. Se crea un objeto Person usando el Builder, estableciendo nombre y edad.
 * 2. El método build() construye el objeto final con los atributos seleccionados.
 * 3. Se imprime la información de la persona creada.
 * 4. El resultado muestra cómo el patrón Builder facilita la creación de objetos flexibles y claros.
 */
public class MainBuilder {
    public static void main(String[] args) {
        // 1. Usamos el Builder para crear una persona
        Person persona = new Person.Builder()
            .setEdad(25)        // edad
            .build();           // construye el objeto

        // 2. Mostramos la información de la persona creada
        System.out.println(persona); // Imprime: Ana, 25 años

        // Explicación del resultado:
        // El patrón Builder permite crear objetos con diferentes atributos de forma clara y ordenada,
        // evitando constructores largos y facilitando la personalización.
    }
}