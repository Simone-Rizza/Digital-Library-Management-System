package com.biblioteca;

import com.biblioteca.collections.Library;
import com.biblioteca.models.Media;
import com.biblioteca.services.LibraryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;

public class StreamApiTest {
    private LibraryService libraryService;
    private Library library;

    @BeforeEach
    void setUp() throws Exception {
        libraryService = new LibraryService("Test Library");
        library = libraryService.getLibrary();
        
        addTestMedia("B001", "Short Book", "Fiction", 100, "book");
        addTestMedia("B002", "Long Book", "Fiction", 500, "book");
        addTestMedia("M001", "Short Movie", "Drama", 90, "movie");
        addTestMedia("M002", "Long Movie", "Action", 180, "movie");
    }

    private void addTestMedia(String id, String title, String genre, int duration, String type) throws Exception {
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        params.put("title", title);
        params.put("genre", genre);
        params.put("releaseDate", LocalDate.of(2020, 1, 1));
        
        if (type.equals("book")) {
            params.put("author", "Test Author");
            params.put("isbn", "123456789" + id.charAt(id.length()-1));
            params.put("pages", duration);
        } else if (type.equals("movie")) {
            params.put("director", "Test Director");
            params.put("durationMinutes", (double) duration);
            params.put("rating", "PG-13");
            params.put("language", "English");
        }
        
        libraryService.addMedia(type, params);
    }

    @Test
    void testGetMediaCountByType() {
        Map<String, Long> counts = library.getMediaCountByType();
        
        assertEquals(2, counts.get("Book"));
        assertEquals(2, counts.get("Movie"));
    }

    @Test
    void testGetMediaCountByGenre() {
        Map<String, Long> counts = library.getMediaCountByGenre();
        
        assertEquals(2, counts.get("Fiction"));
        assertEquals(1, counts.get("Drama"));
        assertEquals(1, counts.get("Action"));
    }

    @Test
    void testGetAvailableMedia() {
        List<Media> available = library.getAvailableMedia();
        assertEquals(4, available.size());
        
        assertTrue(available.stream().allMatch(media -> media.isAvailable()));
    }

    @Test
    void testFindMediaByType() {
        List<Media> books = library.findMediaByType("Book");
        List<Media> movies = library.findMediaByType("Movie");
        
        assertEquals(2, books.size());
        assertEquals(2, movies.size());
        
        assertTrue(books.stream().allMatch(media -> media.getMediaType().equals("Book")));
        assertTrue(movies.stream().allMatch(media -> media.getMediaType().equals("Movie")));
    }

    @Test
    void testGetTopMediaByDuration() {
        List<Media> topMedia = library.getTopMediaByDuration(2);
        
        assertEquals(2, topMedia.size());
        assertTrue(topMedia.get(0).getDuration() >= topMedia.get(1).getDuration());
    }

    @Test
    void testGetAverageDuration() {
        OptionalDouble avgDuration = library.getAverageDuration();
        
        assertTrue(avgDuration.isPresent());
        double expected = (250.0 + 1250.0 + 90.0 + 180.0) / 4.0;
        assertEquals(expected, avgDuration.getAsDouble(), 0.01);
    }

    @Test
    void testComplexCriteria() {
        List<Media> longMedia = library.findMediaWithComplexCriteria(
            media -> media.getDuration() > 200
        );
        
        assertEquals(2, longMedia.size());
    }

    @Test
    void testHasMediaWithTitle() {
        assertTrue(library.hasMediaWithTitle("Short Book"));
        assertFalse(library.hasMediaWithTitle("Nonexistent Book"));
    }
}