package com.vanh.url_shortener_maven;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
public class UrlShortenerMavenApplication {

    public static void main(String[] args) {
        SpringApplication.run(UrlShortenerMavenApplication.class, args);
    }

}
