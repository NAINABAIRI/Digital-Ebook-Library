
package com.ebooklibrary.ebook_library.mapper;

import com.ebooklibrary.ebook_library.dto.BookRequestDto;
import com.ebooklibrary.ebook_library.dto.BookResponseDto;
import com.ebooklibrary.ebook_library.model.Book;

import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    // Convert request DTO into Book entity
    public Book toEntity(BookRequestDto dto) {
        Book book = new Book();

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setDescription(dto.getDescription());
        book.setCategory(dto.getCategory());
        book.setIsbn(dto.getIsbn());
        book.setLanguage(dto.getLanguage());
        book.setPublishedDate(dto.getPublishedDate());
        book.setCoverImageUrl(dto.getCoverImageUrl());

        return book;
    }

    // Update an existing Book entity
    public void updateEntity(BookRequestDto dto, Book book) {
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setDescription(dto.getDescription());
        book.setCategory(dto.getCategory());
        book.setIsbn(dto.getIsbn());
        book.setLanguage(dto.getLanguage());
        book.setPublishedDate(dto.getPublishedDate());
        book.setCoverImageUrl(dto.getCoverImageUrl());
    }

    // Convert Book entity into response DTO
    public BookResponseDto toResponseDto(Book book) {
        BookResponseDto dto = new BookResponseDto();

        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setDescription(book.getDescription());
        dto.setCategory(book.getCategory());
        dto.setIsbn(book.getIsbn());
        dto.setLanguage(book.getLanguage());
        dto.setPublishedDate(book.getPublishedDate());
        dto.setCoverImageUrl(book.getCoverImageUrl());
        dto.setPdfFileName(book.getPdfFileName());
        dto.setCreatedAt(book.getCreatedAt());
        dto.setUpdatedAt(book.getUpdatedAt());

        return dto;
    }
}
