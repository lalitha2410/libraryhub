package com.libraryhub.controller;

import com.libraryhub.dto.request.BookRequest;
import com.libraryhub.dto.response.ApiResponse;
import com.libraryhub.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/books") @RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping public ResponseEntity<ApiResponse.BookResponse> create(@Valid @RequestBody BookRequest req) { return ResponseEntity.ok(bookService.create(req)); }

    @GetMapping public ResponseEntity<Page<ApiResponse.BookResponse>> getAll(
            @RequestParam(required=false) String search,
            @RequestParam(required=false) String genre,
            @RequestParam(required=false) Boolean available,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size) {
        return ResponseEntity.ok(bookService.getAll(search, genre, available, PageRequest.of(page, size, Sort.by("title"))));
    }

    @GetMapping("/{id}") public ResponseEntity<ApiResponse.BookResponse> getById(@PathVariable Long id) { return ResponseEntity.ok(bookService.getById(id)); }

    @PutMapping("/{id}") public ResponseEntity<ApiResponse.BookResponse> update(@PathVariable Long id, @Valid @RequestBody BookRequest req) { return ResponseEntity.ok(bookService.update(id, req)); }

    @DeleteMapping("/{id}") public ResponseEntity<ApiResponse.MessageResponse> delete(@PathVariable Long id) { bookService.delete(id); return ResponseEntity.ok(new ApiResponse.MessageResponse("Book deleted", true)); }
}
