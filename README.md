# Sistema di Gestione Biblioteca Digitale

## Panoramica dell'Applicazione

Questo progetto è un sistema completo di gestione biblioteca digitale sviluppato in Java che implementa quattro design pattern fondamentali della programmazione object-oriented. L'applicazione consente di gestire una collezione di media digitali (libri, ebook, audiolibri e film) attraverso un'interfaccia a console interattiva.

### Funzionalità Principali

- **Gestione Media**: Creazione e gestione di diversi tipi di media (libri, ebook, film, audiolibri)
- **Sistema di Prestiti**: Tracciamento dello stato di disponibilità dei media
- **Ricerca Avanzata**: Ricerca per titolo, autore o contenuto
- **Organizzazione Gerarchica**: Struttura biblioteca con categorie e sottocategorie
- **Navigazione Intelligente**: Iterator personalizzati per diversi tipi di filtri
- **Gestione Eccezioni**: Sistema robusto di gestione errori

## Tecnologie e Pattern di Design Utilizzati

### Tecnologie

- **Java 11+**: Linguaggio principale con supporto per LocalDate, Stream API e lambda expressions
- **JUnit 5**: Framework per unit testing
- **Java Util Logging**: Sistema di logging integrato

### Design Pattern Implementati

#### 1. Factory Pattern
**File**: `src/main/java/com/biblioteca/factory/MediaFactory.java`

**Giustificazione**: Necessario per creare istanze di diversi tipi di media (Book, Ebook, Movie, Audiobook) in modo uniforme e centralizzato, permettendo l'estensibilità futura senza modificare il codice client.

```java
public static Media createMedia(String type, Map<String, Object> parameters) {
    return switch (type.toLowerCase()) {
        case "book" -> createBook(parameters);
        case "ebook" -> createEbook(parameters);
        case "audiobook" -> createAudiobook(parameters);
        case "movie" -> createMovie(parameters);
        default -> throw new IllegalArgumentException("Tipo media non supportato: " + type);
    };
}
```

#### 2. Composite Pattern
**File**: `src/main/java/com/biblioteca/collections/LibraryComponent.java`

**Giustificazione**: Permette di trattare uniformemente oggetti singoli (MediaItem) e composizioni di oggetti (Library, Category), creando una struttura gerarchica flessibile per organizzare i media.

```java
public interface LibraryComponent {
    void add(LibraryComponent component);
    void remove(LibraryComponent component);
    List<Media> getMedia();
    String getName();
    int getSize();
    void display(int depth);
}
```

#### 3. Iterator Pattern
**File**: `src/main/java/com/biblioteca/iterators/MediaIterator.java`

**Giustificazione**: Fornisce un modo uniforme per accedere sequenzialmente agli elementi di una collezione senza esporre la struttura interna, con supporto per filtri personalizzati.

```java
public static MediaIterator byGenre(List<Media> mediaList, String genre) {
    return new MediaIterator(mediaList, 
        media -> media.getGenre().equalsIgnoreCase(genre));
}
```

#### 4. Exception Shielding Pattern
**File**: `src/main/java/com/biblioteca/exceptions/LibraryException.java`

**Giustificazione**: Crea un livello di astrazione per le eccezioni, convertendo eccezioni di sistema in eccezioni specifiche del dominio, migliorando la manutenibilità e l'usabilità.

```java
public class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
    
    public LibraryException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

### Architettura del Sistema

L'applicazione segue un'architettura a livelli:

1. **Presentation Layer**: `Main.java` - Interfaccia utente console
2. **Service Layer**: `LibraryService.java` - Logica di business
3. **Domain Layer**: `models/` - Entità del dominio
4. **Infrastructure Layer**: `collections/`, `factory/`, `iterators/` - Componenti tecnici

## Setup e Istruzioni per l'Esecuzione

### Prerequisiti

- Java 11 o superiore
- JUnit 5 (incluso nel progetto come `junit-platform-console-standalone.jar`)

### Compilazione

#### Script Automatico
```bash
./compile-test.sh
```

### Esecuzione

#### Avvia l'Applicazione
```bash
java -cp build/classes com.biblioteca.Main
```

#### Esegui i Test
```bash
# Tutti i test
java -cp "junit-platform-console-standalone.jar:build/classes:build/test-classes" org.junit.platform.console.ConsoleLauncher --scan-classpath

# Test specifici
java -cp "junit-platform-console-standalone.jar:build/classes:build/test-classes" org.junit.platform.console.ConsoleLauncher --select-class com.biblioteca.MediaFactoryTest
```

### Navigazione nell'Applicazione

L'applicazione presenta un menu interattivo con le seguenti opzioni:

1. **Visualizza tutti i media** - Mostra tutti i media usando l'Iterator Pattern
2. **Cerca media** - Ricerca per termine nel titolo o contenuto
3. **Prendi in prestito** - Cambia lo stato di disponibilità
4. **Restituisci media** - Ripristina la disponibilità
5. **Filtra per genere** - Usa l'Iterator Pattern con filtro per genere
6. **Struttura biblioteca** - Visualizza la gerarchia Composite
7. **Aggiungi nuovo media** - Usa il Factory Pattern per creare nuovi media
0. **Esci** - Chiude l'applicazione

## Diagrammi UML

### Diagramma delle Classi

```mermaid
classDiagram
    class LibraryComponent {
        <<interface>>
        +add(LibraryComponent)
        +remove(LibraryComponent)
        +getMedia() List~Media~
        +getName() String
        +getSize() int
        +display(int)
    }
    
    class Library {
        -name: String
        -components: List~LibraryComponent~
        +Library(String)
        +findCategory(String) Category
    }
    
    class Category {
        -name: String
        -components: List~LibraryComponent~
        +Category(String)
    }
    
    class MediaItem {
        -media: Media
        +MediaItem(Media)
    }
    
    class Media {
        <<abstract>>
        -id: String
        -title: String
        -genre: String
        -releaseDate: LocalDate
        -available: boolean
        +getMediaType() String
        +toString() String
    }
    
    class MediaFactory {
        <<static>>
        +createMedia(String, Map) Media
        -createBook(Map) Book
        -createEbook(Map) Ebook
        -createMovie(Map) Movie
        -createAudiobook(Map) Audiobook
    }
    
    class MediaIterator {
        -mediaList: List~Media~
        -currentIndex: int
        -filter: Predicate~Media~
        +hasNext() boolean
        +next() Media
        +availableOnly(List) MediaIterator
        +byGenre(List, String) MediaIterator
    }
    
    class LibraryService {
        -library: Library
        +addMedia(String, Map)
        +findMediaById(String) Media
        +searchMedia(String) List~Media~
        +borrowMedia(String)
        +returnMedia(String)
    }
    
    LibraryComponent <|-- Library
    LibraryComponent <|-- Category
    LibraryComponent <|-- MediaItem
    Library *-- LibraryComponent
    Category *-- LibraryComponent
    MediaItem *-- Media
    Media <|-- Book
    Media <|-- Ebook
    Media <|-- Movie
    Media <|-- Audiobook
    MediaFactory ..> Media : creates
    MediaIterator --> Media
    LibraryService --> Library
    LibraryService --> MediaFactory
```

### Diagramma Architetturale

```mermaid
graph TD
    A[Main.java - Presentation Layer] --> B[LibraryService - Service Layer]
    B --> C[Library - Domain Layer]
    B --> D[MediaFactory - Infrastructure Layer]
    B --> E[MediaIterator - Infrastructure Layer]
    
    C --> F[LibraryComponent Interface]
    F --> G[Category]
    F --> H[MediaItem]
    
    D --> I[Media Abstract Class]
    I --> J[Book]
    I --> K[Ebook]
    I --> L[Movie]
    I --> M[Audiobook]
    
    B --> N[Exception Handling]
    N --> O[LibraryException]
    N --> P[MediaNotFoundException]
    N --> Q[InvalidDataException]
    
    R[InputValidator] --> B
    S[Logging System] --> B
```

## Limitazioni Note e Sviluppi Futuri

### Limitazioni Correnti

1. **Persistenza Dati**: I dati non vengono salvati permanentemente; vengono persi al riavvio dell'applicazione
2. **Interfaccia Utente**: Solo interfaccia a console, non GUI
3. **Multi-utente**: Non supporta la gestione di più utenti simultanei
4. **Database**: Non utilizza un sistema di database relazionale
5. **Validazione Avanzata**: Validazione di input limitata per alcuni campi specifici

### Sviluppi Futuri

#### Funzionalità Tecniche
- **Persistenza**: Implementazione di salvataggio su file JSON/XML o database SQL
- **GUI**: Interfaccia grafica con JavaFX o Swing
- **API REST**: Servizi web per accesso remoto
- **Multi-threading**: Supporto per operazioni concorrenti

#### Nuove Funzionalità
- **Sistema Utenti**: Gestione account utenti con autenticazione
- **Prenotazioni**: Sistema di prenotazione per media non disponibili
- **Recensioni**: Sistema di valutazione e recensioni
- **Statistiche**: Dashboard con statistiche d'uso
- **Notifiche**: Sistema di notifiche per scadenze e disponibilità

#### Design Pattern Aggiuntivi
- **Observer Pattern**: Per notifiche in tempo reale
- **Strategy Pattern**: Per diversi algoritmi di ricerca
- **Command Pattern**: Per operazioni undo/redo
- **Decorator Pattern**: Per funzionalità aggiuntive sui media