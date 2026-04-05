package com.vanh.url_shortener_maven.controller;


import com.vanh.url_shortener_maven.model.Url;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
    @GetMapping("/")
    public ResponseEntity<String> test() {
        return ResponseEntity.status(HttpStatus.OK).body("Hello World");
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> findById(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK).body("Hello " + id.toString() );
    }
}
