package com.biblioteca.models;

import java.time.LocalDate;

public class Movie extends Media {
    private String director;
    private double durationMinutes;

    public Movie(String id, String title, String genre, LocalDate releaseDate,
                 String director, double durationMinutes) {
        super(id, title, genre, releaseDate);
        this.director = director;
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getMediaType() {
        return "Movie";
    }

    @Override
    public double getDuration() {
        return durationMinutes;
    }

    public String getDirector() { return director; }

    @Override
    public String toString() {
        return String.format("Movie: %s directed by %s (%.0f mins)", 
                           title, director, durationMinutes);
    }
}