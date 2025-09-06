package com.biblioteca.exceptions;

public class InvalidDataException extends LibraryException {
    public InvalidDataException(String message) {
        super("Dati non validi: " + message);
    }
}