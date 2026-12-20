package com.example.demo.Exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;sion
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //Student not found exception (404)
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<String> studentNotFoundException(StudentNotFoundException e) {
        return new ResponseEntity<>(
                e.getMessage(),
                HttpStatus.NOT_FOUND
        );
    }

    //validation exception(400)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {

        Map<String,String> errors = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(error ->{
            errors.put(error.getField() , error.getDefaultMessage());
        });
        return new ResponseEntity<>(
                errors,
                HttpStatus.BAD_REQUEST
        );
    }

    // INVALID JSON(400)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleInvalidJson(
            HttpMessageNotReadableException ex) {

        return new ResponseEntity<>(
                "Invalid JSON request",
                HttpStatus.BAD_REQUEST
        );
    }

    // DATABASE CONSTRAINT VIOLATION(409)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDataIntegrityViolation(
            DataIntegrityViolationException ex) {

        return new ResponseEntity<>(
                "Database constraint violation",
                HttpStatus.CONFLICT
        );
    }

    // Email duplication exception(409)
    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<String> handleDuplicateEmail( DuplicateEmailException e) {
        return new ResponseEntity<>(
                e.getMessage(),
                HttpStatus.CONFLICT
        );
    }
}
