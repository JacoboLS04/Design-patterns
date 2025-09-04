package com.example.solid.srp;

public class MainComplexSRP {
    public static void main(String[] args) {
        User user = new User("Ana");
        UserRepository repo = new UserRepository();
        UserNotifier notifier = new UserNotifier();
        repo.save(user); // Imprime: Guardando en BD: Ana
        notifier.notify(user); // Imprime: Notificando a: Ana
    }
}
