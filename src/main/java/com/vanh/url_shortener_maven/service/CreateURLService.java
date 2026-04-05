package com.vanh.url_shortener_maven.service;

import com.vanh.url_shortener_maven.model.Url;
import com.vanh.url_shortener_maven.repository.UrlRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.css.Counter;

import java.util.HashMap;

@Service
@Slf4j
public class CreateURLService {
    private UrlRepository urlRepository;
    private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String BASE_URL = "http://localhost:8080/";

    @Autowired
    public CreateURLService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;

    }


    public String base62(Long id) {
        StringBuilder shortenURL = new StringBuilder();

        while (id > 0) {
            shortenURL.append(BASE62.charAt((int) (id%BASE62.length())));
            id = id / 62;
        }

        shortenURL.reverse();

        return BASE_URL + shortenURL;
    }

    @Transactional
    public Url createUrl(String longUrl) {
        Url newUrl = Url.Builder.newBuilder()
                .longURL(longUrl)
                .build();

        Url savedUrl = urlRepository.save(newUrl);
        log.info("Created url with longURL {}", savedUrl.getLongURL());

        String shortenUrl = base62(savedUrl.getId());
        savedUrl.setShortenURL(shortenUrl);

        Url completeUrl = urlRepository.save(savedUrl);
        log.info("Update url with shortenURL {}", savedUrl.getShortenURL());

        return completeUrl;
    }
}
