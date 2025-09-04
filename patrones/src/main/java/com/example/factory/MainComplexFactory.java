package com.example.factory;

/**
 * Main para probar el ejemplo avanzado de Factory Method.
 * Se crean vehículos con diferentes atributos y se muestra su comportamiento.
 *
 * Paso a paso:
 * 1. Se crean diferentes vehículos usando la fábrica, pasando tipo, modelo, año y atributo extra.
 *    - Para coches, el atributo extra indica si es automático.
 *    - Para bicicletas, el atributo extra indica si es eléctrica.
 * 2. Se llama al método drive() de cada vehículo, mostrando su comportamiento y atributos.
 * 3. El resultado muestra cómo el Factory Method permite crear objetos complejos y variados sin modificar el código cliente.
 */
public class MainComplexFactory {
    public static void main(String[] args) {
        // Creamos un coche automático
        Vehicle v1 = VehicleFactory.createVehicle("car", "Toyota Corolla", 2022, true);
        // Creamos una bicicleta eléctrica
        Vehicle v2 = VehicleFactory.createVehicle("bike", "Specialized Turbo", 2023, true);
        // Creamos un coche manual
        Vehicle v3 = VehicleFactory.createVehicle("car", "Mazda 3", 2020, false);
        // Creamos una bicicleta normal
        Vehicle v4 = VehicleFactory.createVehicle("bike", "BMX", 2019, false);

        // Mostramos el comportamiento de cada vehículo
        v1.drive(); // Conduciendo un coche automático. Modelo: Toyota Corolla, Año: 2022
        v2.drive(); // Conduciendo una bicicleta eléctrica. Modelo: Specialized Turbo, Año: 2023
        v3.drive(); // Conduciendo un coche manual. Modelo: Mazda 3, Año: 2020
        v4.drive(); // Conduciendo una bicicleta normal. Modelo: BMX, Año: 2019

        // Explicación del resultado:
        // Cada vehículo se crea con diferentes atributos y comportamientos,
        // demostrando la flexibilidad y escalabilidad del patrón Factory Method.
    }
}
