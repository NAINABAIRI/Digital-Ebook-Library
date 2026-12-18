
package com.ebooklibrary.ebook_library.service;

import com.ebooklibrary.ebook_library.dto.BookRequestDto;
import com.ebooklibrary.ebook_library.dto.BookResponseDto;
import com.ebooklibrary.ebook_library.exception.ResourceNotFoundException;
import com.ebooklibrary.ebook_library.mapper.BookMapper;
import com.ebooklibrary.ebook_library.model.Book;
import com.ebooklibrary.ebook_library.repository.BookRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private BookMapper bookMapper;

    @InjectMocks
    private BookService bookService;

    @Test
    void shouldGetAllBooks() {

        Book book = mock(Book.class);
        BookResponseDto responseDto = mock(BookResponseDto.class);

        when(bookRepository.findAll()).thenReturn(List.of(book));
        when(bookMapper.toResponseDto(book)).thenReturn(responseDto);

        List<BookResponseDto> result = bookService.getAllBooks();

        assertEquals(1, result.size());
        assertSame(responseDto, result.get(0));

        verify(bookRepository).findAll();
    }

    @Test
    void shouldGetBookById() {

        Book book = mock(Book.class);
        BookResponseDto responseDto = mock(BookResponseDto.class);

        when(bookRepository.findById("book-1"))
                .thenReturn(Optional.of(book));

        when(bookMapper.toResponseDto(book)).thenReturn(responseDto);

        BookResponseDto result = bookService.getBookById("book-1");

        assertSame(responseDto, result);
        verify(bookRepository).findById("book-1");
    }

    @Test
    void shouldThrowExceptionWhenBookNotFound() {

        when(bookRepository.findById("invalid-id"))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> bookService.getBookById("invalid-id")
        );
    }

    @Test
    void shouldSaveBook() {

        BookRequestDto requestDto = mock(BookRequestDto.class);
        Book book = mock(Book.class);
        Book savedBook = mock(Book.class);
        BookResponseDto responseDto = mock(BookResponseDto.class);

        when(bookMapper.toEntity(requestDto)).thenReturn(book);
        when(bookRepository.save(book)).thenReturn(savedBook);
        when(bookMapper.toResponseDto(savedBook)).thenReturn(responseDto);

        BookResponseDto result = bookService.saveBook(requestDto);

        assertSame(responseDto, result);

        verify(bookRepository).save(book);
    }

    @Test
    void shouldUpdateBook() {

        BookRequestDto requestDto = mock(BookRequestDto.class);
        Book existingBook = mock(Book.class);
        BookResponseDto responseDto = mock(BookResponseDto.class);

        when(bookRepository.findById("book-1"))
                .thenReturn(Optional.of(existingBook));

        when(bookRepository.save(existingBook)).thenReturn(existingBook);

        when(bookMapper.toResponseDto(existingBook))
                .thenReturn(responseDto);

        BookResponseDto result =
                bookService.updateBook("book-1", requestDto);

        assertSame(responseDto, result);

        verify(bookMapper).updateEntity(requestDto, existingBook);
        verify(bookRepository).save(existingBook);
    }

    @Test
    void shouldDeleteBook() {

        when(bookRepository.existsById("book-1")).thenReturn(true);

        bookService.deleteBook("book-1");

        verify(bookRepository).deleteById("book-1");
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistingBook() {

        when(bookRepository.existsById("invalid-id")).thenReturn(false);

        assertThrows(
                ResourceNotFoundException.class,
                () -> bookService.deleteBook("invalid-id")
        );

        verify(bookRepository, never()).deleteById(anyString());
    }
}
