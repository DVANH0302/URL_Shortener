package com.vanh.url_shortener_maven.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UrlController {

    @GetMapping("/url")
    public ResponseEntity<String> getUrl() {
        return ResponseEntity.ok("url");
    }
}
