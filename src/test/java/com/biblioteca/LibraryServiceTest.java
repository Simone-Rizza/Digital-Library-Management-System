package com.biblioteca;

import com.biblioteca.exceptions.*;
import com.biblioteca.models.Media;
import com.biblioteca.services.LibraryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibraryServiceTest {
    private LibraryService libraryService;
    private Map<String, Object> validBookParams;

    @BeforeEach
    void setUp() {
        libraryService = new LibraryService("Test Library");
        
        validBookParams = new HashMap<>();
        validBookParams.put("id", "B001");
        validBookParams.put("title", "Test Book");
        validBookParams.put("genre", "Fiction");
        validBookParams.put("releaseDate", LocalDate.of(2020, 1, 1));
        validBookParams.put("author", "Test Author");
        validBookParams.put("isbn", "1234567890");
        validBookParams.put("pages", 200);
        validBookParams.put("category", "Books");
    }

    @Test
    void testAddValidMedia() throws LibraryException {
        assertDoesNotThrow(() -> {
            libraryService.addMedia("book", validBookParams);
        });
        
        List<Media> results = libraryService.searchMedia("Test Book");
        assertEquals(1, results.size());
        assertEquals("Test Book", results.get(0).getTitle());
    }

    @Test
    void testAddInvalidMedia() {
        Map<String, Object> invalidParams = new HashMap<>();
        invalidParams.put("id", "");
        invalidParams.put("title", "");
        
        assertThrows(LibraryException.class, () -> {
            libraryService.addMedia("book", invalidParams);
        });
    }

    @Test
    void testFindMediaById() throws LibraryException {
        libraryService.addMedia("book", validBookParams);
        
        Media found = libraryService.findMediaById("B001");
        assertNotNull(found);
        assertEquals("Test Book", found.getTitle());
    }

    @Test
    void testMediaNotFound() {
        assertThrows(MediaNotFoundException.class, () -> {
            libraryService.findMediaById("NONEXISTENT");
        });
    }

    @Test
    void testBorrowAndReturn() throws LibraryException {
        libraryService.addMedia("book", validBookParams);
        
        libraryService.borrowMedia("B001");
        Media borrowed = libraryService.findMediaById("B001");
        assertFalse(borrowed.isAvailable());
        
        libraryService.returnMedia("B001");
        Media returned = libraryService.findMediaById("B001");
        assertTrue(returned.isAvailable());
    }

    @Test
    void testSearchWithInvalidInput() {
        assertThrows(InvalidDataException.class, () -> {
            libraryService.searchMedia("");
        });
        
        assertThrows(InvalidDataException.class, () -> {
            libraryService.searchMedia(null);
        });
    }
}