package com.biblioteca;

import com.biblioteca.utils.InputValidator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

public class InputValidatorTest {

    @Test
    void testValidString() {
        assertTrue(InputValidator.isValidString("Test Title"));
        assertTrue(InputValidator.isValidString("Book123"));
        assertTrue(InputValidator.isValidString("Title with spaces"));
        
        assertFalse(InputValidator.isValidString(""));
        assertFalse(InputValidator.isValidString(null));
        assertFalse(InputValidator.isValidString("   "));
        assertFalse(InputValidator.isValidString("Title<script>"));
    }

    @Test
    void testValidId() {
        assertTrue(InputValidator.isValidId("B001"));
        assertTrue(InputValidator.isValidId("book_123"));
        assertTrue(InputValidator.isValidId("item-456"));
        
        assertFalse(InputValidator.isValidId(""));
        assertFalse(InputValidator.isValidId(null));
        assertFalse(InputValidator.isValidId("id with spaces"));
        assertFalse(InputValidator.isValidId("id<script>"));
    }

    @Test
    void testValidISBN() {
        assertTrue(InputValidator.isValidISBN("1234567890"));
        assertTrue(InputValidator.isValidISBN("1234567890123"));
        assertTrue(InputValidator.isValidISBN("978-0-123456-78-9"));
        
        assertFalse(InputValidator.isValidISBN(""));
        assertFalse(InputValidator.isValidISBN(null));
        assertFalse(InputValidator.isValidISBN("123"));
        assertFalse(InputValidator.isValidISBN("abcd567890"));
    }

    @Test
    void testValidNumber() {
        assertTrue(InputValidator.isValidNumber(100));
        assertTrue(InputValidator.isValidNumber(25.5));
        assertTrue(InputValidator.isValidNumber(1));
        
        assertFalse(InputValidator.isValidNumber(0));
        assertFalse(InputValidator.isValidNumber(-5));
        assertFalse(InputValidator.isValidNumber(null));
        assertFalse(InputValidator.isValidNumber(Double.NaN));
        assertFalse(InputValidator.isValidNumber(Double.POSITIVE_INFINITY));
    }

    @Test
    void testValidDate() {
        assertTrue(InputValidator.isValidDate(LocalDate.of(2020, 1, 1)));
        assertTrue(InputValidator.isValidDate(LocalDate.of(1900, 12, 31)));
        assertTrue(InputValidator.isValidDate(LocalDate.now()));
        
        assertFalse(InputValidator.isValidDate(null));
        assertFalse(InputValidator.isValidDate(LocalDate.now().plusDays(1)));
        assertFalse(InputValidator.isValidDate(LocalDate.of(1700, 1, 1)));
    }

    @Test
    void testSanitizeString() {
        assertEquals("Test Title", InputValidator.sanitizeString("Test Title"));
        assertEquals("Clean text", InputValidator.sanitizeString("Clean text"));
        assertEquals("", InputValidator.sanitizeString(""));
        assertEquals("", InputValidator.sanitizeString(null));
        assertEquals("Safe script text", InputValidator.sanitizeString("Safe <script> text"));
        assertEquals("No quotes", InputValidator.sanitizeString("No \"quotes\""));
    }
}