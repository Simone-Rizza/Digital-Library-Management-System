package com.biblioteca;

import com.biblioteca.factory.MediaFactory;
import com.biblioteca.models.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class MediaFactoryTest {
    private Map<String, Object> bookParams;
    private Map<String, Object> movieParams;

    @BeforeEach
    void setUp() {
        bookParams = new HashMap<>();
        bookParams.put("id", "B001");
        bookParams.put("title", "Il Signore degli Anelli");
        bookParams.put("genre", "Fantasy");
        bookParams.put("releaseDate", LocalDate.of(1954, 7, 29));
        bookParams.put("author", "J.R.R. Tolkien");
        bookParams.put("isbn", "9780261103252");
        bookParams.put("pages", 1178);

        movieParams = new HashMap<>();
        movieParams.put("id", "M001");
        movieParams.put("title", "Inception");
        movieParams.put("genre", "Sci-Fi");
        movieParams.put("releaseDate", LocalDate.of(2010, 7, 16));
        movieParams.put("director", "Christopher Nolan");
        movieParams.put("durationMinutes", 148.0);
        movieParams.put("rating", "PG-13");
        movieParams.put("language", "English");
    }

    @Test
    void testCreateBook() {
        Media media = MediaFactory.createMedia("book", bookParams);
        
        assertNotNull(media);
        assertTrue(media instanceof Book);
        assertEquals("Il Signore degli Anelli", media.getTitle());
        assertEquals("Book", media.getMediaType());
    }

    @Test
    void testCreateMovie() {
        Media media = MediaFactory.createMedia("movie", movieParams);
        
        assertNotNull(media);
        assertTrue(media instanceof Movie);
        assertEquals("Inception", media.getTitle());
        assertEquals("Movie", media.getMediaType());
        assertEquals(148.0, media.getDuration());
    }

    @Test
    void testCreateEbook() {
        Map<String, Object> ebookParams = new HashMap<>(bookParams);
        ebookParams.put("format", "PDF");
        ebookParams.put("fileSizeMB", 25.5);
        
        Media media = MediaFactory.createMedia("ebook", ebookParams);
        
        assertNotNull(media);
        assertTrue(media instanceof Ebook);
        assertEquals("Ebook", media.getMediaType());
    }

    @Test
    void testInvalidMediaType() {
        assertThrows(IllegalArgumentException.class, () -> {
            MediaFactory.createMedia("dvd", bookParams);
        });
    }
}