
package com.ebooklibrary.ebook_library.controller;

import com.ebooklibrary.ebook_library.dto.BookRequestDto;
import com.ebooklibrary.ebook_library.dto.BookResponseDto;
import com.ebooklibrary.ebook_library.service.BookService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Get all books
    @GetMapping
    public List<BookResponseDto> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Search books
    @GetMapping("/search")
    public List<BookResponseDto> searchBooks(
            @RequestParam String keyword) {
        return bookService.searchBooks(keyword);
    }

    // Get book by ID
    @GetMapping("/{id}")
    public BookResponseDto getBookById(@PathVariable String id) {
        return bookService.getBookById(id);
    }

    // Add a new book
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponseDto addBook(
            @Valid @RequestBody BookRequestDto requestDto) {
        return bookService.saveBook(requestDto);
    }

    // Update an existing book
    @PutMapping("/{id}")
    public BookResponseDto updateBook(
            @PathVariable String id,
            @Valid @RequestBody BookRequestDto requestDto) {
        return bookService.updateBook(id, requestDto);
    }

    // Delete a book
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(@PathVariable String id) {
        bookService.deleteBook(id);
    }
}
