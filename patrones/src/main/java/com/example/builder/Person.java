package com.example.builder;

// Ejemplo sencillo del patrón Builder
// El patrón Builder permite construir objetos complejos paso a paso.
public class Person {
    private String nombre;
    private int edad;

    // Constructor privado, solo accesible por el Builder
    private Person(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Clase interna Builder para construir objetos Person
    public static class Builder {
        private String nombre;
        private int edad;

        // Método para establecer el nombre
        public Builder setNombre(String nombre) {
            this.nombre = nombre;
            return this;
        }
        // Método para establecer la edad
        public Builder setEdad(int edad) {
            this.edad = edad;
            return this;
        }
        // Método que construye el objeto Person
        public Person build() {
            return new Person(nombre, edad);
        }
    }

    // Método para mostrar la información de la persona
    public String toString() {
        return nombre + ", " + edad + " años";
    }
}

// Resultado: Podemos crear objetos Person de forma flexible y clara.
// Ejemplo de uso en MainBuilder.java
