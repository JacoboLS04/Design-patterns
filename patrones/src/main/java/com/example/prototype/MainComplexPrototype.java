package com.example.prototype;

/**
 * Main para probar el ejemplo avanzado de Prototype.
 * Se crea un documento, se edita, se clona y se edita la copia.
 * Se muestra la información y el historial de ambos documentos.
 *
 * Paso a paso:
 * 1. Se crea un documento original con título, contenido y autor.
 * 2. Se edita el documento original y se guarda el historial.
 * 3. Se clona el documento para crear una versión para otro empleado.
 * 4. Se edita la copia y se guarda el historial.
 * 5. Se muestra la información y el historial de ambos documentos.
 * 6. El resultado muestra cómo el patrón Prototype permite duplicar objetos complejos y mantener su historial.
 */
public class MainComplexPrototype {
    public static void main(String[] args) {
        // 1. Creamos un documento original
        Document contrato = new Document("Contrato Laboral", "Texto legal inicial", "Lic. Pérez");

        // 2. Editamos el documento original
        contrato.edit("Texto legal revisado", "Lic. Gómez");

        // 3. Clonamos el documento para crear una versión para otro empleado
        Document contratoCopia = contrato.clone();

        // 4. Editamos la copia
        contratoCopia.edit("Texto legal para empleado B", "Lic. Ramírez");

        // 5. Mostramos información de ambos documentos
        System.out.println("--- Documento original ---");
        contrato.printInfo();
        System.out.println("\n--- Documento clonado ---");
        contratoCopia.printInfo();

        // Explicación del resultado:
        // El patrón Prototype permite duplicar objetos complejos (con historial, autor, etc.)
        // y seguir trabajando con cada copia de forma independiente.
    }
}
