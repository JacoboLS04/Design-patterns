package com.example.builder;

public class MainComplexBuilder {
    public static void main(String[] args) {
        // Construimos una casa personalizada usando el Builder
        House casa = new House.Builder() // 1. Se crea un objeto House usando el Builder, estableciendo cada atributo de forma flexible.
            .setRooms(4)      // 4 habitaciones
            .setGarage(true)  // con garaje
            .setPool(true)    // con piscina
            .setColor("Azul") // color azul
            .build();         // construye el objeto

        // Mostramos la información de la casa creada
        System.out.println(casa); // Casa: 4 habitaciones, con garaje, con piscina, color Azul

        // Explicación del resultado:
        // El patrón Builder permite crear objetos con muchos atributos de forma clara y ordenada,
        // evitando constructores largos y facilitando la personalización.
    }
}
