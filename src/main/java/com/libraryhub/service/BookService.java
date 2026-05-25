package com.libraryhub.service;

import com.libraryhub.dto.request.BookRequest;
import com.libraryhub.dto.response.ApiResponse;
import com.libraryhub.entity.Book;
import com.libraryhub.exception.*;
import com.libraryhub.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public ApiResponse.BookResponse create(BookRequest req) {
        if (bookRepository.existsByIsbn(req.getIsbn())) throw new BadRequestException("ISBN already exists");
        return map(bookRepository.save(Book.builder()
                .isbn(req.getIsbn()).title(req.getTitle()).author(req.getAuthor())
                .publisher(req.getPublisher()).genre(req.getGenre())
                .publicationYear(req.getPublicationYear())
                .totalCopies(req.getTotalCopies()).availableCopies(req.getTotalCopies())
                .description(req.getDescription()).build()));
    }

    public Page<ApiResponse.BookResponse> getAll(String search, String genre, Boolean available, Pageable pageable) {
        return bookRepository.findWithFilters(search, genre, available, pageable).map(this::map);
    }

    public ApiResponse.BookResponse getById(Long id) {
        return map(bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found")));
    }

    @Transactional
    public ApiResponse.BookResponse update(Long id, BookRequest req) {
        Book b = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        int diff = req.getTotalCopies() - b.getTotalCopies();
        b.setTitle(req.getTitle()); b.setAuthor(req.getAuthor()); b.setPublisher(req.getPublisher());
        b.setGenre(req.getGenre()); b.setPublicationYear(req.getPublicationYear());
        b.setTotalCopies(req.getTotalCopies()); b.setAvailableCopies(Math.max(0, b.getAvailableCopies() + diff));
        b.setDescription(req.getDescription());
        return map(bookRepository.save(b));
    }

    public void delete(Long id) {
        bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        bookRepository.deleteById(id);
    }

    private ApiResponse.BookResponse map(Book b) {
        return ApiResponse.BookResponse.builder()
                .id(b.getId()).isbn(b.getIsbn()).title(b.getTitle()).author(b.getAuthor())
                .publisher(b.getPublisher()).genre(b.getGenre()).publicationYear(b.getPublicationYear())
                .totalCopies(b.getTotalCopies()).availableCopies(b.getAvailableCopies())
                .description(b.getDescription()).createdAt(b.getCreatedAt()).build();
    }
}
