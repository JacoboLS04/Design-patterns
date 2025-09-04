package com.example.singleton;

/**
 * Main para probar el ejemplo avanzado de Singleton.
 * Se utiliza un Logger global para registrar eventos en toda la aplicación.
 *
 * Paso a paso:
 * 1. Se obtiene la instancia única del Logger usando getInstance().
 * 2. Se registran varios mensajes usando el método log().
 * 3. Se consulta el último mensaje registrado con getLastLog().
 * 4. El resultado muestra cómo el Singleton permite tener un único punto de acceso para el registro de eventos.
 */
public class MainComplexSingleton {
    public static void main(String[] args) {
        // 1. Obtenemos la instancia única del Logger
        Logger logger = Logger.getInstance();

        // 2. Registramos eventos en el sistema
        logger.log("Inicio del sistema");
        logger.log("Usuario accedió");

        // 3. Consultamos el último mensaje registrado
        System.out.println("Último log: " + logger.getLastLog()); // Último log: Usuario accedió

        // Explicación del resultado:
        // El patrón Singleton asegura que todos los registros se hagan en la misma instancia,
        // permitiendo un control centralizado y seguro del historial de eventos.
    }
}
