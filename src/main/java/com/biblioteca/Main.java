package com.biblioteca;

import com.biblioteca.collections.Library;
import com.biblioteca.exceptions.LibraryException;
import com.biblioteca.exceptions.MediaNotFoundException;
import com.biblioteca.iterators.MediaIterator;
import com.biblioteca.models.Media;
import com.biblioteca.services.LibraryService;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.ConsoleHandler;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());
    private static LibraryService libraryService;
    private static Scanner scanner;

    public static void main(String[] args) {
        try {
            // Disabilita temporaneamente i log di startup
            setLoggingLevel(Level.SEVERE);
            
            initializeApplication();
            loadSampleData();
            
            // Riabilita i log per gli eventi durante l'uso
            setLoggingLevel(Level.INFO);
            
            runMainMenu();
        } catch (Exception e) {
            logger.severe("Errore nell'applicazione: " + e.getMessage());
            System.err.println("Errore critico: " + e.getMessage());
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }
    
    private static void setLoggingLevel(Level level) {
        Logger rootLogger = Logger.getLogger("");
        for (var handler : rootLogger.getHandlers()) {
            if (handler instanceof ConsoleHandler) {
                handler.setLevel(level);
            }
        }
    }

    private static void initializeApplication() {
        String libraryName = "Biblioteca Digitale";
        libraryService = new LibraryService(libraryName);
        scanner = new Scanner(System.in);
        
        System.out.println("=== " + libraryName + " ===");
        System.out.println("Sistema di gestione biblioteca inizializzato");
        logger.info("Applicazione avviata");
    }

    private static void loadSampleData() {
        try {
            Map<String, Object> bookParams = new HashMap<>();
            bookParams.put("id", "B001");
            bookParams.put("title", "Il Nome della Rosa");
            bookParams.put("genre", "Mystery");
            bookParams.put("releaseDate", LocalDate.of(1980, 1, 1));
            bookParams.put("author", "Umberto Eco");
            bookParams.put("isbn", "9788845292613");
            bookParams.put("pages", 624);
            bookParams.put("category", "Romanzi");
            libraryService.addMedia("book", bookParams);

            Map<String, Object> ebookParams = new HashMap<>();
            ebookParams.put("id", "E001");
            ebookParams.put("title", "1984");
            ebookParams.put("genre", "Dystopian");
            ebookParams.put("releaseDate", LocalDate.of(1949, 6, 8));
            ebookParams.put("author", "George Orwell");
            ebookParams.put("isbn", "9780451524935");
            ebookParams.put("pages", 328);
            ebookParams.put("category", "Ebooks");
            libraryService.addMedia("ebook", ebookParams);

            Map<String, Object> movieParams = new HashMap<>();
            movieParams.put("id", "M001");
            movieParams.put("title", "Blade Runner 2049");
            movieParams.put("genre", "Sci-Fi");
            movieParams.put("releaseDate", LocalDate.of(2017, 10, 6));
            movieParams.put("director", "Denis Villeneuve");
            movieParams.put("durationMinutes", 164.0);
            movieParams.put("category", "Movies");
            libraryService.addMedia("movie", movieParams);

            System.out.println("Dati di esempio caricati con successo");
            
        } catch (LibraryException e) {
            logger.warning("Errore caricamento dati di esempio: " + e.getMessage());
        }
    }

    private static void runMainMenu() {
        boolean running = true;
        
        while (running) {
            printMainMenu();
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choice) {
                    case 1 -> displayAllMedia();
                    case 2 -> searchMedia();
                    case 3 -> borrowMedia();
                    case 4 -> returnMedia();
                    case 5 -> displayByGenre();
                    case 6 -> displayLibraryStructure();
                    case 7 -> addNewMedia();
                    case 0 -> {
                        running = false;
                        System.out.println("Arrivederci!");
                    }
                    default -> System.out.println("Opzione non valida");
                }
                
            } catch (NumberFormatException e) {
                System.out.println("Inserire un numero valido");
            } catch (Exception e) {
                System.out.println("Errore: " + e.getMessage());
                logger.warning("Errore menu: " + e.getMessage());
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n=== MENU PRINCIPALE ===");
        System.out.println("1. Visualizza tutti i media");
        System.out.println("2. Cerca media");
        System.out.println("3. Prendi in prestito");
        System.out.println("4. Restituisci media");
        System.out.println("5. Filtra per genere");
        System.out.println("6. Struttura biblioteca");
        System.out.println("7. Aggiungi nuovo media");
        System.out.println("0. Esci");
        System.out.print("Scegli un'opzione: ");
    }

    private static void displayAllMedia() {
        try {
            List<Media> allMedia = libraryService.getLibrary().getMedia();
            
            if (allMedia.isEmpty()) {
                System.out.println("Nessun media disponibile");
                return;
            }
            
            System.out.println("\n=== TUTTI I MEDIA ===");
            MediaIterator iterator = new MediaIterator(allMedia);
            int count = 1;
            
            while (iterator.hasNext()) {
                Media media = iterator.next();
                System.out.printf("%d. %s [%s] %s\n", 
                    count++, media.toString(), media.getId(),
                    media.isAvailable() ? "✓" : "✗");
            }
            
        } catch (Exception e) {
            System.out.println("Errore visualizzazione media: " + e.getMessage());
        }
    }

    private static void searchMedia() {
        try {
            System.out.print("Inserisci termine di ricerca: ");
            String searchTerm = scanner.nextLine().trim();
            
            List<Media> results = libraryService.searchMedia(searchTerm);
            
            if (results.isEmpty()) {
                System.out.println("Nessun risultato trovato");
                return;
            }
            
            System.out.println("\n=== RISULTATI RICERCA ===");
            for (int i = 0; i < results.size(); i++) {
                Media media = results.get(i);
                System.out.printf("%d. %s [%s] %s\n", 
                    i + 1, media.toString(), media.getId(),
                    media.isAvailable() ? "Disponibile" : "Non disponibile");
            }
            
        } catch (LibraryException e) {
            System.out.println("Errore ricerca: " + e.getMessage());
        }
    }

    private static void borrowMedia() {
        try {
            System.out.print("Inserisci ID del media da prendere in prestito: ");
            String mediaId = scanner.nextLine().trim();
            
            libraryService.borrowMedia(mediaId);
            System.out.println("Media preso in prestito con successo!");
            
        } catch (LibraryException e) {
            System.out.println("Errore prestito: " + e.getMessage());
        }
    }

    private static void returnMedia() {
        try {
            System.out.print("Inserisci ID del media da restituire: ");
            String mediaId = scanner.nextLine().trim();
            
            libraryService.returnMedia(mediaId);
            System.out.println("Media restituito con successo!");
            
        } catch (LibraryException e) {
            System.out.println("Errore restituzione: " + e.getMessage());
        }
    }

    private static void displayByGenre() {
        try {
            // Mostra i generi disponibili
            List<Media> allMedia = libraryService.getLibrary().getMedia();
            Set<String> availableGenres = allMedia.stream()
                .map(Media::getGenre)
                .collect(Collectors.toSet());
            
            System.out.println("\n=== GENERI DISPONIBILI ===");
            availableGenres.forEach(genre -> System.out.println("- " + genre));
            
            System.out.print("\nInserisci genere da filtrare: ");
            String genre = scanner.nextLine().trim();
            
            List<Media> filtered = libraryService.getLibrary().filterByGenre(genre);
            
            if (filtered.isEmpty()) {
                System.out.println("Nessun media trovato per il genere: " + genre);
                return;
            }
            
            System.out.println("\n=== MEDIA GENERE: " + genre.toUpperCase() + " ===");
            MediaIterator iterator = MediaIterator.byGenre(
                libraryService.getLibrary().getMedia(), genre);
            
            int count = 1;
            while (iterator.hasNext()) {
                Media media = iterator.next();
                System.out.printf("%d. %s %s\n", 
                    count++, media.toString(),
                    media.isAvailable() ? "✓" : "✗");
            }
            
        } catch (Exception e) {
            System.out.println("Errore filtro genere: " + e.getMessage());
        }
    }

    private static void displayLibraryStructure() {
        System.out.println("\n=== STRUTTURA BIBLIOTECA ===");
        Library library = libraryService.getLibrary();
        library.display(0);
    }

    private static void addNewMedia() {
        try {
            System.out.println("\n=== AGGIUNGI NUOVO MEDIA ===");
            System.out.println("Seleziona il tipo di media:");
            System.out.println("1. Libro");
            System.out.println("2. Ebook");
            System.out.println("3. Film");
            System.out.println("4. Audiolibro");
            System.out.print("Scegli tipo (1-4): ");
            
            int type = Integer.parseInt(scanner.nextLine().trim());
            
            Map<String, Object> params = new HashMap<>();
            
            // Dati comuni a tutti i media
            System.out.print("ID: ");
            String id = scanner.nextLine().trim();
            
            // Controlla se l'ID esiste già
            try {
                libraryService.findMediaById(id);
                System.out.println("Errore: ID già esistente!");
                return;
            } catch (MediaNotFoundException e) {
                // ID non trovato, va bene
            }
            
            params.put("id", id);
            
            System.out.print("Titolo: ");
            params.put("title", scanner.nextLine().trim());
            
            System.out.print("Genere: ");
            params.put("genre", scanner.nextLine().trim());
            
            System.out.print("Anno di pubblicazione (YYYY): ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            params.put("releaseDate", LocalDate.of(year, 1, 1));
            
            switch (type) {
                case 1 -> addBookData(params);
                case 2 -> addEbookData(params);
                case 3 -> addMovieData(params);
                case 4 -> addAudiobookData(params);
                default -> {
                    System.out.println("Tipo non valido");
                    return;
                }
            }
            
            // Aggiungi il media alla biblioteca
            String mediaType = switch (type) {
                case 1 -> "book";
                case 2 -> "ebook";
                case 3 -> "movie";
                case 4 -> "audiobook";
                default -> "book";
            };
            
            libraryService.addMedia(mediaType, params);
            System.out.println("✅ Media aggiunto con successo!");
            
        } catch (NumberFormatException e) {
            System.out.println("Errore: inserire un numero valido");
        } catch (Exception e) {
            System.out.println("Errore aggiunta media: " + e.getMessage());
        }
    }
    
    private static void addBookData(Map<String, Object> params) {
        System.out.print("Autore: ");
        params.put("author", scanner.nextLine().trim());
        
        System.out.print("ISBN: ");
        params.put("isbn", scanner.nextLine().trim());
        
        System.out.print("Numero pagine: ");
        params.put("pages", Integer.parseInt(scanner.nextLine().trim()));
        
        params.put("category", "Romanzi");
    }
    
    private static void addEbookData(Map<String, Object> params) {
        System.out.print("Autore: ");
        params.put("author", scanner.nextLine().trim());
        
        System.out.print("ISBN: ");
        params.put("isbn", scanner.nextLine().trim());
        
        System.out.print("Numero pagine: ");
        params.put("pages", Integer.parseInt(scanner.nextLine().trim()));
        
        params.put("category", "Ebooks");
    }
    
    private static void addMovieData(Map<String, Object> params) {
        System.out.print("Regista: ");
        params.put("director", scanner.nextLine().trim());
        
        System.out.print("Durata (minuti): ");
        params.put("durationMinutes", Double.parseDouble(scanner.nextLine().trim()));
        
        params.put("category", "Movies");
    }
    
    private static void addAudiobookData(Map<String, Object> params) {
        System.out.print("Autore: ");
        params.put("author", scanner.nextLine().trim());
        
        System.out.print("ISBN: ");
        params.put("isbn", scanner.nextLine().trim());
        
        System.out.print("Narratore: ");
        params.put("narrator", scanner.nextLine().trim());
        
        System.out.print("Durata (minuti): ");
        params.put("durationMinutes", Double.parseDouble(scanner.nextLine().trim()));
        
        params.put("category", "Audiobooks");
    }
}