package com.example.solid.srp;

// Ejemplo complejo SRP: separación de responsabilidades
class User {
    private String name;
    public User(String name) { this.name = name; }
    public String getName() { return name; }
}

class UserRepository {
    public void save(User user) {
        System.out.println("Guardando en BD: " + user.getName());
    }
}

class UserNotifier {
    public void notify(User user) {
        System.out.println("Notificando a: " + user.getName());
    }
}
