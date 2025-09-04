package com.example.singleton;

/**
 * Main para probar el ejemplo sencillo de Singleton.
 * Se obtiene la instancia única de la clase y se demuestra que siempre es la misma.
 *
 * Paso a paso:
 * 1. Se obtiene la instancia única de SimpleSingleton usando getInstancia().
 * 2. Se obtiene otra referencia a la instancia única.
 * 3. Se verifica que ambas referencias apuntan al mismo objeto.
 * 4. Se llama a un método de la instancia.
 * 5. El resultado muestra cómo el patrón Singleton garantiza una única instancia global.
 */
public class MainSingleton {
    public static void main(String[] args) {
        // 1. Obtenemos la instancia única
        SimpleSingleton s1 = SimpleSingleton.getInstancia();
        // 2. Obtenemos otra referencia a la instancia única
        SimpleSingleton s2 = SimpleSingleton.getInstancia();

        // 3. Ambas referencias apuntan al mismo objeto
        System.out.println(s1 == s2); // Imprime: true

        // 4. Llamamos a un método de la instancia
        s1.saludar(); // Imprime: Hola, soy un Singleton!

        // Explicación del resultado:
        // El patrón Singleton asegura que solo exista una instancia global,
        // útil para recursos compartidos como configuración, logs, etc.
    }
}