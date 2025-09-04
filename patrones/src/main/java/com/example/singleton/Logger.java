package com.example.singleton;

// Ejemplo complejo del patrón Singleton: Logger global
public class Logger {
    private static Logger instance;
    private String lastLog = "";

    private Logger() {}

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        lastLog = message;
        System.out.println("LOG: " + message);
    }

    public String getLastLog() {
        return lastLog;
    }
}
