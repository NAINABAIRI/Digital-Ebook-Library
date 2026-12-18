
package com.ebooklibrary.ebook_library.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

        // Handle validation errors (400 Bad Request)
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String, Object>> handleValidationException(
                        MethodArgumentNotValidException exception) {

                String errors = exception.getBindingResult()
                                .getFieldErrors()
                                .stream()
                                .map(error -> error.getDefaultMessage())
                                .collect(Collectors.joining(", "));

                Map<String, Object> response = Map.of(
                                "timestamp", Instant.now().toString(),
                                "status", HttpStatus.BAD_REQUEST.value(),
                                "error", "Bad Request",
                                "message", errors);

                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                .body(response);
        }

        // Handle resource not found errors (404 Not Found)
        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<Map<String, Object>> handleNotFoundException(
                        ResourceNotFoundException exception) {

                Map<String, Object> response = Map.of(
                                "timestamp", Instant.now().toString(),
                                "status", HttpStatus.NOT_FOUND.value(),
                                "error", "Not Found",
                                "message", exception.getMessage());

                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body(response);
        }
}
