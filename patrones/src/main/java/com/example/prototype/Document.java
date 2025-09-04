package com.example.prototype;

import java.util.ArrayList;
import java.util.List;

/**
 * Ejemplo avanzado del patrón Prototype: clonación de documentos con historial y autores.
 * Este ejemplo simula un sistema de gestión documental donde se pueden crear, editar y clonar documentos.
 */
public class Document implements Cloneable {
    private String title;
    private String content;
    private String author;
    private List<String> history;

    /**
     * Constructor para crear un documento nuevo.
     * @param title Título del documento
     * @param content Contenido del documento
     * @param author Autor que crea el documento
     */
    public Document(String title, String content, String author) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.history = new ArrayList<>();
        this.history.add("Creado por " + author);
    }

    /**
     * Edita el contenido del documento y guarda el historial de edición.
     * @param newContent Nuevo contenido
     * @param editor Nombre del editor
     */
    public void edit(String newContent, String editor) {
        this.content = newContent;
        this.history.add("Editado por " + editor);
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getAuthor() { return author; }
    public List<String> getHistory() { return history; }

    /**
     * Crea una copia profunda del documento, incluyendo historial.
     * El título se marca como copia.
     */
    public Document clone() {
        try {
            Document copy = (Document) super.clone();
            copy.history = new ArrayList<>(this.history); // Copia el historial
            copy.title = this.title + " (Copia)";
            return copy;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    /**
     * Muestra la información completa del documento.
     */
    public void printInfo() {
        System.out.println("Título: " + title);
        System.out.println("Autor: " + author);
        System.out.println("Contenido: " + content);
        System.out.println("Historial: " + history);
    }
}
