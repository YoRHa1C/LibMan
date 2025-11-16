package com.example;

/**
 * Model class representing a Library Document (e.g., Book, Journal).
 */
public class Document {
    private String documentId; // ISBN or internal ID
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;

    // Default constructor
    public Document() {
    }

    // Parameterized constructor (omitting copies for brevity)
    public Document(String documentId, String title, String author) {
        this.documentId = documentId;
        this.title = title;
        this.author = author;
    }

    // --- Getters ---
    public String getDocumentId() {
        return documentId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    // --- Setters ---
    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    @Override
    public String toString() {
        return "Document [documentId=" + documentId + ", title=" + title + ", author=" + author + "]";
    }
}