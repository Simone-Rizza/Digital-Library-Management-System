package com.biblioteca.services;

import com.biblioteca.collections.*;
import com.biblioteca.exceptions.*;
import com.biblioteca.factory.MediaFactory;
import com.biblioteca.models.Media;
import com.biblioteca.utils.InputValidator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import java.util.logging.Level;

public class LibraryService {
    private static final Logger logger = Logger.getLogger(LibraryService.class.getName());
    private Library library;

    public LibraryService(String libraryName) {
        this.library = new Library(libraryName);
        logger.info("Biblioteca '" + libraryName + "' creata");
    }

    public void addMedia(String type, Map<String, Object> parameters) throws LibraryException {
        try {
            validateMediaParameters(parameters);
            Media media = MediaFactory.createMedia(type, parameters);
            
            String categoryName = (String) parameters.get("category");
            if (categoryName == null) {
                categoryName = "General";
            }
            
            Category category = library.findCategory(categoryName);
            if (category == null) {
                category = new Category(categoryName);
                library.add(category);
                logger.info("Nuova categoria creata: " + categoryName);
            }
            
            category.add(new MediaItem(media));
            logger.info("Media aggiunto: " + media.getTitle());
            
        } catch (IllegalArgumentException e) {
            logger.log(Level.WARNING, "Errore creazione media: " + e.getMessage());
            throw new InvalidDataException(e.getMessage());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Errore inaspettato durante aggiunta media", e);
            throw new LibraryException("Errore durante l'aggiunta del media", e);
        }
    }

    public Media findMediaById(String mediaId) throws MediaNotFoundException {
        try {
            List<Media> allMedia = library.getMedia();
            return allMedia.stream()
                    .filter(media -> media.getId().equals(mediaId))
                    .findFirst()
                    .orElseThrow(() -> new MediaNotFoundException(mediaId));
        } catch (Exception e) {
            // Non logghiamo l'errore per ID non trovato - è un caso normale
            throw new MediaNotFoundException(mediaId);
        }
    }

    public List<Media> searchMedia(String searchTerm) throws LibraryException {
        try {
            if (!InputValidator.isValidString(searchTerm)) {
                throw new InvalidDataException("Termine di ricerca non valido");
            }
            
            // Ricerca più ampia: titolo, autore, regista
            List<Media> results = library.getMedia().stream()
                .filter(media -> {
                    String term = searchTerm.toLowerCase();
                    return media.getTitle().toLowerCase().contains(term) ||
                           (media.toString().toLowerCase().contains(term));
                })
                .toList();
                
            logger.info("Ricerca '" + searchTerm + "' - trovati " + results.size() + " risultati");
            return results;
            
        } catch (InvalidDataException e) {
            throw e;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Errore durante ricerca", e);
            throw new LibraryException("Errore durante la ricerca", e);
        }
    }

    public void borrowMedia(String mediaId) throws LibraryException {
        try {
            Media media = findMediaById(mediaId);
            if (!media.isAvailable()) {
                throw new LibraryException("Media non disponibile per il prestito");
            }
            
            media.setAvailable(false);
            logger.info("Media prestato: " + media.getTitle());
            
        } catch (MediaNotFoundException e) {
            throw e;
        } catch (LibraryException e) {
            // Rilancia le LibraryException specifiche senza modificarle
            throw e;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Errore durante prestito", e);
            throw new LibraryException("Errore durante il prestito", e);
        }
    }

    public void returnMedia(String mediaId) throws LibraryException {
        try {
            Media media = findMediaById(mediaId);
            media.setAvailable(true);
            logger.info("Media restituito: " + media.getTitle());
            
        } catch (MediaNotFoundException e) {
            throw e;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Errore durante restituzione", e);
            throw new LibraryException("Errore durante la restituzione", e);
        }
    }

    private void validateMediaParameters(Map<String, Object> parameters) throws InvalidDataException {
        if (parameters == null || parameters.isEmpty()) {
            throw new InvalidDataException("Parametri mancanti");
        }
        
        String title = (String) parameters.get("title");
        if (!InputValidator.isValidString(title)) {
            throw new InvalidDataException("Titolo non valido");
        }
        
        String id = (String) parameters.get("id");
        if (!InputValidator.isValidString(id)) {
            throw new InvalidDataException("ID non valido");
        }
    }

    public Library getLibrary() {
        return library;
    }
}