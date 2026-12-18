
package com.ebooklibrary.ebook_library.service;

import com.ebooklibrary.ebook_library.dto.BookRequestDto;
import com.ebooklibrary.ebook_library.dto.BookResponseDto;
import com.ebooklibrary.ebook_library.exception.ResourceNotFoundException;
import com.ebooklibrary.ebook_library.mapper.BookMapper;
import com.ebooklibrary.ebook_library.model.Book;
import com.ebooklibrary.ebook_library.repository.BookRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private static final Logger logger = LoggerFactory.getLogger(BookService.class);

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(
            BookRepository bookRepository,
            BookMapper bookMapper) {

        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    // Get all books
    public List<BookResponseDto> getAllBooks() {
        logger.info("Fetching all books");

        List<BookResponseDto> books = bookRepository.findAll()
                .stream()
                .map(bookMapper::toResponseDto)
                .toList();

        logger.info("Successfully fetched {} books", books.size());

        return books;
    }

    // Get book by ID
    public BookResponseDto getBookById(String id) {
        logger.info("Fetching book with ID: {}", id);

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Book not found with ID: {}", id);
                    return new ResourceNotFoundException(
                            "Book not found with ID: " + id);
                });

        return bookMapper.toResponseDto(book);
    }

    // Add a new book
    public BookResponseDto saveBook(BookRequestDto requestDto) {
        logger.info("Adding a new book: {}", requestDto.getTitle());

        Book book = bookMapper.toEntity(requestDto);

        Book savedBook = bookRepository.save(book);

        logger.info("Book created successfully with ID: {}", savedBook.getId());

        return bookMapper.toResponseDto(savedBook);
    }

    // Update an existing book
    public BookResponseDto updateBook(String id, BookRequestDto requestDto) {
        logger.info("Updating book with ID: {}", id);

        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Cannot update. Book not found with ID: {}", id);
                    return new ResourceNotFoundException(
                            "Book not found with ID: " + id);
                });

        bookMapper.updateEntity(requestDto, existingBook);

        Book updatedBook = bookRepository.save(existingBook);

        logger.info("Book updated successfully with ID: {}", id);

        return bookMapper.toResponseDto(updatedBook);
    }

    // Delete a book
    public void deleteBook(String id) {
        logger.info("Deleting book with ID: {}", id);

        if (!bookRepository.existsById(id)) {
            logger.warn("Cannot delete. Book not found with ID: {}", id);

            throw new ResourceNotFoundException(
                    "Book not found with ID: " + id);
        }

        bookRepository.deleteById(id);

        logger.info("Book deleted successfully with ID: {}", id);
    }

    // Check whether a book exists
    public boolean bookExists(String id) {
        logger.debug("Checking whether book exists with ID: {}", id);

        return bookRepository.existsById(id);
    }

    // Search books by title, author, or category
    public List<BookResponseDto> searchBooks(String keyword) {
        logger.info("Searching books with keyword: {}", keyword);

        List<BookResponseDto> books = bookRepository
                .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrCategoryContainingIgnoreCase(
                        keyword, keyword, keyword)
                .stream()
                .map(bookMapper::toResponseDto)
                .toList();

        logger.info("Search completed. Found {} books", books.size());

        return books;
    }
}
