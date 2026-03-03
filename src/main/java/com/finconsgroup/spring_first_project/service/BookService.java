package com.finconsgroup.spring_first_project.service;

import com.finconsgroup.spring_first_project.dto.request.BookRequestDto;
import com.finconsgroup.spring_first_project.dto.response.BookResponseDto;

import java.util.List;
import java.util.NoSuchElementException;

public interface BookService {

    /**
     * Creates a new book and returns the created resource.
     */
    BookResponseDto create(BookRequestDto request);

    /**
     * Returns a book by its id.
     * @throws NoSuchElementException if the book does not exist.
     */
    BookResponseDto getById(Long id);

    /**
     * Returns all books.
     */
    List<BookResponseDto> getAll();

    /**
     * Updates an existing book by id (PUT semantics).
     * @throws NoSuchElementException if the book does not exist.
     */
    BookResponseDto update(Long id, BookRequestDto request);

    /**
     * Deletes a book by id.
     * @throws NoSuchElementException if the book does not exist.
     */
    void delete(Long id);
}