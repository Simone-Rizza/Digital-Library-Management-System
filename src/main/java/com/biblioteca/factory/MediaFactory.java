package com.biblioteca.factory;

import com.biblioteca.models.*;
import java.time.LocalDate;
import java.util.Map;

public class MediaFactory {
    
    public static Media createMedia(String type, Map<String, Object> parameters) {
        return switch (type.toLowerCase()) {
            case "book" -> createBook(parameters);
            case "ebook" -> createEbook(parameters);
            case "audiobook" -> createAudiobook(parameters);
            case "movie" -> createMovie(parameters);
            default -> throw new IllegalArgumentException("Tipo media non supportato: " + type);
        };
    }

    private static Book createBook(Map<String, Object> params) {
        return new Book(
            (String) params.get("id"),
            (String) params.get("title"),
            (String) params.get("genre"),
            (LocalDate) params.get("releaseDate"),
            (String) params.get("author"),
            (String) params.get("isbn"),
            (Integer) params.get("pages")
        );
    }

    private static Ebook createEbook(Map<String, Object> params) {
        return new Ebook(
            (String) params.get("id"),
            (String) params.get("title"),
            (String) params.get("genre"),
            (LocalDate) params.get("releaseDate"),
            (String) params.get("author"),
            (String) params.get("isbn"),
            (Integer) params.get("pages")
        );
    }

    private static Audiobook createAudiobook(Map<String, Object> params) {
        return new Audiobook(
            (String) params.get("id"),
            (String) params.get("title"),
            (String) params.get("genre"),
            (LocalDate) params.get("releaseDate"),
            (String) params.get("author"),
            (String) params.get("isbn"),
            (String) params.get("narrator"),
            (Double) params.get("durationMinutes")
        );
    }

    private static Movie createMovie(Map<String, Object> params) {
        return new Movie(
            (String) params.get("id"),
            (String) params.get("title"),
            (String) params.get("genre"),
            (LocalDate) params.get("releaseDate"),
            (String) params.get("director"),
            (Double) params.get("durationMinutes")
        );
    }
}