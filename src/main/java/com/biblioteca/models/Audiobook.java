package com.biblioteca.models;

import java.time.LocalDate;

public class Audiobook extends Book {
    private String narrator;
    private double durationMinutes;

    public Audiobook(String id, String title, String genre, LocalDate releaseDate,
                     String author, String isbn, String narrator, 
                     double durationMinutes) {
        super(id, title, genre, releaseDate, author, isbn, 0); // pages = 0 per audiobook
        this.narrator = narrator;
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getMediaType() {
        return "Audiobook";
    }

    @Override
    public double getDuration() {
        return durationMinutes;
    }

    public String getNarrator() { return narrator; }

    @Override
    public String toString() {
        return String.format("Audiobook: %s by %s, narrated by %s (%.1f mins)", 
                           title, getAuthor(), narrator, durationMinutes);
    }
}