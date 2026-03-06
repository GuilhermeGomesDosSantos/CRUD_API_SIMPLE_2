package com.example.crud.CRUD.API.Simple2.controller;

import org.springframework.http.HttpMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class controllerTestConnection {
    @GetMapping("/test")
    public ResponseEntity<String> testConnection(){
        return ResponseEntity.ok().body("Hello World");
    }
}
