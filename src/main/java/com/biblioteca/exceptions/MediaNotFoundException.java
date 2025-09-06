package com.biblioteca.exceptions;

public class MediaNotFoundException extends LibraryException {
    public MediaNotFoundException(String mediaId) {
        super("Media con ID '" + mediaId + "' non trovato");
    }
}