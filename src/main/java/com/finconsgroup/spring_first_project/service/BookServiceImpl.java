package com.finconsgroup.spring_first_project.service;

import com.finconsgroup.spring_first_project.dto.request.BookRequestDto;
import com.finconsgroup.spring_first_project.dto.response.BookResponseDto;
import com.finconsgroup.spring_first_project.mapper.BookMapper;
import com.finconsgroup.spring_first_project.model.Book;
import com.finconsgroup.spring_first_project.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    //dipendenza
    private final BookRepository bookRepository;


    public BookServiceImpl(BookRepository bookRepository) {
        //constructor injection dependency
        this.bookRepository = bookRepository;
    }

    public BookResponseDto create(BookRequestDto request) {
        // Convert incoming request DTO into a Book entity
        Book book = BookMapper.INSTANCE.toEntity(request);

        // Persist the entity using the repository
        Book savedBook = bookRepository.save(book);

        // Convert the saved entity into a response DTO
        return BookMapper.INSTANCE.toResponseDto(savedBook);
    }


    @Override
    public BookResponseDto getById(Long id) {
        Book bookObtained = bookRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Book not found"));
        return BookMapper.INSTANCE.toResponseDto(bookObtained); //in caso tutto okay fai così
    }

    @Override
    public List<BookResponseDto> getAll() {
        //1. prendere tutti con .findAll
        //2. devo trasformare una lista di book in una lista di BookResponseDto
        //3. restituisco la lista
        return bookRepository.findAll()
                .stream()
                .map(book -> BookMapper.INSTANCE.toResponseDto(book))
                .toList();
    }

    @Override
    public BookResponseDto update(Long id, BookRequestDto request) {
        //TODO da fare
        return null;
    }

    @Override
    public void delete(Long id) {
        // TODO da fare
    }
}
