package com.biblioteca.models;

import java.time.LocalDate;

public class Ebook extends Book {
    private boolean downloadable;

    public Ebook(String id, String title, String genre, LocalDate releaseDate,
                 String author, String isbn, int pages) {
        super(id, title, genre, releaseDate, author, isbn, pages);
        this.downloadable = true;
    }

    @Override
    public String getMediaType() {
        return "Ebook";
    }

    public boolean isDownloadable() { return downloadable; }
    public void setDownloadable(boolean downloadable) { this.downloadable = downloadable; }

    @Override
    public String toString() {
        return String.format("Ebook: %s by %s (%d pages)", title, getAuthor(), getPages());
    }
}