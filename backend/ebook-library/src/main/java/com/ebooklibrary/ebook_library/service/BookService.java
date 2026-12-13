
package com.ebooklibrary.ebook_library.service;

import com.ebooklibrary.ebook_library.model.Book;
import com.ebooklibrary.ebook_library.repository.BookRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get book by ID
    public Optional<Book> getBookById(String id) {
        return bookRepository.findById(id);
    }

    // Add or save a book
    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    // Delete a book
    public void deleteBook(String id) {
        bookRepository.deleteById(id);
    }

    // Check whether a book exists
    public boolean bookExists(String id) {
        return bookRepository.existsById(id);
    }

    // Search books by title, author, or category
    public List<Book> searchBooks(String keyword) {
        return bookRepository
                .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrCategoryContainingIgnoreCase(
                        keyword,
                        keyword,
                        keyword);
    }
}
