package com.example.builder;

// Ejemplo complejo del patrón Builder: construcción de una casa
public class House {
    private int rooms;
    private boolean garage;
    private boolean pool;
    private String color;

    private House(int rooms, boolean garage, boolean pool, String color) {
        this.rooms = rooms;
        this.garage = garage;
        this.pool = pool;
        this.color = color;
    }

    /////////////////////////////////
    

    
    public static class Builder {
        private int rooms;
        private boolean garage;
        private boolean pool;
        private String color = "Blanco";

        public Builder setRooms(int rooms) {
            this.rooms = rooms;
            return this;
        }
        public Builder setGarage(boolean garage) {
            this.garage = garage;
            return this;
        }
        public Builder setPool(boolean pool) {
            this.pool = pool;
            return this;
        }
        public Builder setColor(String color) {
            this.color = color;
            return this;
        }
        public House build() {
            return new House(rooms, garage, pool, color);
        }
    }

    public String toString() {
        return "Casa: " + rooms + " habitaciones, " + (garage ? "con garaje, " : "sin garaje, ") + (pool ? "con piscina, " : "sin piscina, ") + "color " + color;
    }
}
