package com.vanh.url_shortener_maven.service;

import com.vanh.url_shortener_maven.UrlShortenerMavenApplication;
import com.vanh.url_shortener_maven.model.Url;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = UrlShortenerMavenApplication.class)
public class CreateURLServiceTest {
    private CreateURLService createURLService;

    @Autowired
    public CreateURLServiceTest(CreateURLService createURLService) {
        this.createURLService = createURLService;
    }

    @Test
    void testBase62(){
        assertEquals("http://localhost:8080/q0U", createURLService.base62(100000L));   // Example for digit
    }

    @Test
    void createUrl() {
        Url savedUrl  = createURLService.createUrl("https://www.google.com");
        System.out.println(savedUrl.toString());
    }
}
