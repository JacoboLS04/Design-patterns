package com.example.builder;

// Ejemplo sencillo del patrón Builder
public class PersonBuilder {
    private String nombre;
    private int edad;

    private PersonBuilder(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public static class Builder {
        private String nombre;
        private int edad;

        public Builder setNombre(String nombre) {
            this.nombre = nombre;
            return this;
        }
        public Builder setEdad(int edad) {
            this.edad = edad;
            return this;
        }
        public PersonBuilder build() {
            return new PersonBuilder(nombre, edad);
        }
    }

    public String toString() {
        return nombre + ", " + edad + " años";
    }
}
