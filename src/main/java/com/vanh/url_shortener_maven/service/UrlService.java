package com.vanh.url_shortener_maven.service;

import com.vanh.url_shortener_maven.model.Url;
import com.vanh.url_shortener_maven.repository.UrlRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class UrlService {
    private UrlRepository urlRepository;
    private final StringRedisTemplate stringRedisTemplate;

    private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    @Autowired
    public UrlService(UrlRepository urlRepository,  StringRedisTemplate stringRedisTemplate) {
        this.urlRepository = urlRepository;
        this.stringRedisTemplate = stringRedisTemplate;

    }


    public String base62(Long id) {
        StringBuilder shortenURL = new StringBuilder();

        while (id > 0) {
            shortenURL.append(BASE62.charAt((int) (id%BASE62.length())));
            id = id / 62;
        }

        shortenURL.reverse();

        return shortenURL.toString();
    }

    @Transactional
    public Url createUrl(String longUrl) {

        Url existedUrl = urlRepository.findByLongURL(longUrl).orElse(null);

        if (existedUrl != null) {
            return existedUrl;
        }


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

    public String getLongUrl(String shortenURL) {

        // Find in cache first
        String cached = stringRedisTemplate.opsForValue().get(shortenURL);

        if (cached != null) {
            log.info("Get url with shortenURL {} through CACHE", shortenURL);
            return cached;
        }

        // query db if cache miss
        Url url =  urlRepository.findByShortenURL(shortenURL).orElseThrow(
                () -> new RuntimeException(String.format("Url with longURL %s not found", shortenURL))
                );

        // update cache if cache miss
        stringRedisTemplate.opsForValue().set(shortenURL, url.getLongURL(), 24, TimeUnit.HOURS);

        log.info("Update url with shortenURL {} in CACHE -> long Url {}", shortenURL, url.getLongURL());
        return url.getLongURL();

    }
}
