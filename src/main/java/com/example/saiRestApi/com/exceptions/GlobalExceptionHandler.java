package com.example.saiRestApi.com.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<String> handleProductNotFound(ProductNotFoundException ex) {
     return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : " + ex.getMessage());
    }

    @ExceptionHandler(InvalidCategoryException.class)
    public ResponseEntity<String> handleProductNotFound(InvalidCategoryException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error : " + ex.getMessage());
    }
}
