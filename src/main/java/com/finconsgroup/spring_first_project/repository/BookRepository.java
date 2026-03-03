package com.finconsgroup.spring_first_project.repository;

import com.finconsgroup.spring_first_project.model.Book;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class BookRepository {
    /**
     * Simulates a database table using an in-memory map (id -> book).
     */
    private final Map<Long, Book> booksById = new HashMap<>();

    /**
     * Simulates an auto-increment primary key.
     */
    private long nextId = 1L;

    /**
     * Loads some sample data on startup (simulates pre-existing DB rows).
     */
    public BookRepository() {
        // Seed data (simulate existing rows in DB)
        save(Book.builder().title("Clean Code").price(35.00).author("Robert C. Martin").build());
        save(Book.builder().title("Effective Java").price(45.00).author("Joshua Bloch").build());
        save(Book.builder().title("Spring in Action").price(40.00).author("Craig Walls").build());
    }

    /**
     * Returns all books (simulates SELECT * FROM books).
     */
    public List<Book> findAll() {
        // Defensive copy: callers cannot mutate the internal store directly.
        // .values() restituisce tutti i valori e quindi tutti i book
        //e restituisce una lista di questi oggetti
        //arraylist di book
        return new ArrayList<>(booksById.values());
    }

    /**
     * Returns a book by id (simulates SELECT ... WHERE id = ?).
     */
    public Optional<Book> findById(Long id) {
        //restituisce un opzionale con o il valore dentro oppure null
       Book b = booksById.get(id); //potrebbe essere null se non esiste quella chiave
        if(b == null)
            return Optional.empty();
        else
            return Optional.of(b);

    }

    /**
     * Persists a new book (simulates INSERT).
     * The repository is responsible for generating the id.
     */
    public Book save(Book book) {
        //controllo sul null
        if (book == null) {
            throw new IllegalArgumentException("Book must not be null");
        }

        Long id = nextId++; //incremento
        //creazione dell'oggetto da memorizzare
        Book toStore = Book.builder()
                .id(id)
                .title(book.getTitle())
                .price(book.getPrice())
                .author(book.getAuthor())
                .build();

        booksById.put(id, toStore); //lo inserisce nella mappa

        // Return a copy to avoid leaking internal references
        //fai attenzione perché stai restituendo un nuovo oggetto da zero
        return Book.builder()
                .id(toStore.getId())
                .title(toStore.getTitle())
                .price(toStore.getPrice())
                .author(toStore.getAuthor())
                .build();
    }

    /**
     * Updates an existing book (simulates UPDATE).
     * In an in-memory store, this might overwrite the stored entry.
     */
    public Book update(Book book) {
        // TODO
        return null;
    }

    /**
     * Deletes a book by id (simulates DELETE WHERE id = ?).
     */
    public void deleteById(Long id) {
        // TODO
    }

    /**
     * Checks if a book exists by id.
     */
    public boolean existsById(Long id) {
        return booksById.containsKey(id);
    }
}
