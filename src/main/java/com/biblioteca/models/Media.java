package com.biblioteca.models;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Media {
    protected String id;
    protected String title;
    protected String genre;
    protected LocalDate releaseDate;
    protected boolean available;

    public Media(String id, String title, String genre, LocalDate releaseDate) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.releaseDate = releaseDate;
        this.available = true;
    }

    public abstract String getMediaType();
    public abstract double getDuration();

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public LocalDate getReleaseDate() { return releaseDate; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Media media)) return false;
        return Objects.equals(id, media.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("%s: %s (%s) - %s", getMediaType(), title, genre, releaseDate.getYear());
    }
}