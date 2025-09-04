package com.example.solid.srp;

public class MainSRP {
    public static void main(String[] args) {
        UserManager gestor = new UserManager();
        gestor.saveUser("Juan"); // Imprime: Usuario guardado: Juan
    }
}
