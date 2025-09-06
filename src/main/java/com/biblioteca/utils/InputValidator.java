package com.biblioteca.utils;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class InputValidator {
    private static final Pattern SAFE_STRING_PATTERN = Pattern.compile("^[a-zA-Z0-9\\s\\-.,!?()]+$");
    private static final Pattern ID_PATTERN = Pattern.compile("^[a-zA-Z0-9_-]+$");
    private static final Pattern ISBN_PATTERN = Pattern.compile("^\\d{10}(\\d{3})?$");

    public static boolean isValidString(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        
        String trimmed = input.trim();
        if (trimmed.length() > 255) {
            return false;
        }
        
        return SAFE_STRING_PATTERN.matcher(trimmed).matches();
    }

    public static boolean isValidId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        
        String trimmed = id.trim();
        return trimmed.length() <= 50 && ID_PATTERN.matcher(trimmed).matches();
    }

    public static boolean isValidISBN(String isbn) {
        if (isbn == null) {
            return false;
        }
        
        String cleanISBN = isbn.replaceAll("-", "");
        return ISBN_PATTERN.matcher(cleanISBN).matches();
    }

    public static boolean isValidNumber(Object number) {
        if (number == null) {
            return false;
        }
        
        if (number instanceof Integer) {
            return (Integer) number > 0;
        }
        
        if (number instanceof Double) {
            Double d = (Double) number;
            return d > 0 && !d.isNaN() && !d.isInfinite();
        }
        
        return false;
    }

    public static boolean isValidDate(LocalDate date) {
        if (date == null) {
            return false;
        }
        
        LocalDate now = LocalDate.now();
        return !date.isAfter(now) && date.isAfter(LocalDate.of(1800, 1, 1));
    }

    public static String sanitizeString(String input) {
        if (input == null) {
            return "";
        }
        
        String processed = input.trim().replaceAll("[<>\"'&]", "");
        return processed.substring(0, Math.min(processed.length(), 255));
    }
}