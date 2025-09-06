package com.biblioteca.models;

import java.time.LocalDate;

public class Book extends Media {
    private String author;
    private String isbn;
    private int pages;

    public Book(String id, String title, String genre, LocalDate releaseDate, 
                String author, String isbn, int pages) {
        super(id, title, genre, releaseDate);
        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
    }

    @Override
    public String getMediaType() {
        return "Book";
    }

    @Override
    public double getDuration() {
        return pages * 2.5; // stima minuti lettura
    }

    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getPages() { return pages; }

    @Override
    public String toString() {
        return String.format("Book: %s by %s (%d pages)", title, author, pages);
    }
}