package com.example.crud.CRUD.API.Simple2.infra.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionsError {
    @ExceptionHandler(Exception.class)
    public ResponseEntity error404(Exception ex){
        System.out.println(ex.getLocalizedMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: " + ex.getMessage());
    }
}
