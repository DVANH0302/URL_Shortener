package com.vanh.url_shortener_maven.controller;

import com.vanh.url_shortener_maven.dto.CreateUrlRequest;
import com.vanh.url_shortener_maven.model.Url;
import com.vanh.url_shortener_maven.service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/")
public class UrlController {
    private final UrlService urlService;
    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }
    
    @PostMapping("/shorten")
    public ResponseEntity<Url> shortenURL(@RequestBody CreateUrlRequest createUrlRequest) {
        Url theUrl = urlService.createUrl(createUrlRequest.getLongUrl());
        return ResponseEntity.ok(theUrl);
    }

    @GetMapping("/{shortenUrl}")
    public ResponseEntity<Void> getUrl(@PathVariable String shortenUrl) {

        String longUrl = urlService.getLongUrl(shortenUrl);

        return ResponseEntity.status(HttpStatus.MOVED_PERMANENTLY)
                .location(URI.create(longUrl))
                .build();
    }
}
