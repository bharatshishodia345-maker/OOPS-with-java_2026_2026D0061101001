package com.example.library.controller;

import com.example.library.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/books")
public class BookController {

    // In-memory storage: book ID is the key and Book object is the value.
    private final Map<Integer, Book> books = new ConcurrentHashMap<>();

    // b) Add a new book.
    @PostMapping
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        if (book.getId() == null || book.getTitle() == null
                || book.getAuthor() == null || book.getCategory() == null
                || book.getAvailableCopies() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "All book fields are required."));
        }

        if (book.getAvailableCopies() < 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Available copies cannot be negative."));
        }

        if (books.containsKey(book.getId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "A book with this ID already exists."));
        }

        books.put(book.getId(), book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    // c1) Retrieve all books.
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(new ArrayList<>(books.values()));
    }

    // c2) Retrieve one book by ID.
    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Integer id) {
        Book book = books.get(id);

        if (book == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Book not found with ID: " + id));
        }

        return ResponseEntity.ok(book);
    }

    // d) Update all book details.
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Integer id,
                                        @RequestBody Book updatedBook) {
        if (!books.containsKey(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Book not found with ID: " + id));
        }

        if (updatedBook.getTitle() == null || updatedBook.getAuthor() == null
                || updatedBook.getCategory() == null
                || updatedBook.getAvailableCopies() == null
                || updatedBook.getAvailableCopies() < 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Provide valid title, author, category and availableCopies."));
        }

        Book book = new Book(id, updatedBook.getTitle(), updatedBook.getAuthor(),
                updatedBook.getCategory(), updatedBook.getAvailableCopies());

        books.put(id, book);
        return ResponseEntity.ok(book);
    }

    // e) Delete a book by ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Integer id) {
        Book removedBook = books.remove(id);

        if (removedBook == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Book not found with ID: " + id));
        }

        return ResponseEntity.ok(Map.of("message", "Book deleted successfully."));
    }
}
