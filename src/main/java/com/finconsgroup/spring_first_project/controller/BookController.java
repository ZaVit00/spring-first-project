package com.finconsgroup.spring_first_project.controller;

import com.finconsgroup.spring_first_project.dto.request.BookRequestDto;
import com.finconsgroup.spring_first_project.dto.response.BookResponseDto;
import com.finconsgroup.spring_first_project.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        //iniezione della dipendenza
        this.bookService = bookService;
    }

    /**
     * Creates a new book resource.
     * Returns HTTP 201 (Created) with the created book in the response body.
     */
    @PostMapping
    public ResponseEntity<BookResponseDto> create(@RequestBody BookRequestDto request) {

        // Delegate business logic to the service layer (controller should stay thin)
        BookResponseDto created = bookService.create(request);

        // 201 Created is the typical status code for successful resource creation
        return ResponseEntity.status(201).body(created);
    }

    /**
     * Returns a single book by id.
     * Returns HTTP 200 (OK) with the book in the response body.
     *
     * Note: if the service throws an exception when the book does not exist,
     * you can later translate that exception into HTTP 404 using @ControllerAdvice.
     */
    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getById(@PathVariable Long id) {

        // Retrieve the resource from service
        BookResponseDto book = bookService.getById(id);

        // 200 OK with the resource in the body
        return ResponseEntity.ok(book);
    }

    /**
     * Returns all books.
     * Returns HTTP 200 (OK) with the list in the response body.
     */
    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getAll() {

        // Retrieve all resources from service
        List<BookResponseDto> books = bookService.getAll();

        // 200 OK with the list in the body
        return ResponseEntity.ok(books);
    }

    // update and delete intentionally not implemented yet
    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> update(@PathVariable Long id,
                                                  @RequestBody BookRequestDto request) {
        return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return null;
    }
}