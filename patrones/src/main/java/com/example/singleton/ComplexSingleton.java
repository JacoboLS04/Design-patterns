package com.example.singleton;

/**
 * Ejemplo complejo del patrón Singleton: Logger global
 * El patrón Singleton garantiza que solo exista una instancia de la clase en toda la aplicación.
 * Aquí, Logger se usa para registrar mensajes globalmente.
 */
public class ComplexSingleton {
    // 1. Instancia única de la clase
    private static ComplexSingleton instance;

    // 2. Último mensaje registrado
    private String lastLog = "";

    // 3. Constructor privado para evitar instanciación externa
    private ComplexSingleton() {}

    // 4. Método estático para obtener la instancia única
    public static ComplexSingleton getInstance() {
        if (instance == null) {
            // Si no existe, la creamos
            instance = new ComplexSingleton();
        }
        // Devolvemos la instancia única
        return instance;
    }

    // 5. Método para registrar un mensaje
    public void log(String message) {
        lastLog = message;
        System.out.println("LOG: " + message);
    }

    // 6. Método para obtener el último mensaje registrado
    public String getLastLog() {
        return lastLog;
    }

    // Resultado: Solo existe una instancia de ComplexSingleton en toda la aplicación.
    // Ejemplo de uso:
    // ComplexSingleton logger = ComplexSingleton.getInstance();
    // logger.log("Mensaje de prueba");
    // System.out.println(logger.getLastLog());
}
