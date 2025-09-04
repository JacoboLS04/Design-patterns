package com.example.solid;

// Principio de Responsabilidad Única (SRP)
// Una clase debe tener una sola razón para cambiar.
// Aquí, la clase solo se encarga de guardar usuarios.
public class SingleResponsibility {
    // Método para guardar un usuario
    public void saveUser(String name) {
        // Simula guardar el usuario mostrando un mensaje
        System.out.println("Usuario guardado: " + name);
    }
}

// Resultado: Si queremos cambiar la forma de guardar usuarios, solo cambiamos esta clase.
// Ejemplo de uso en MainSingleResponsibility.java
