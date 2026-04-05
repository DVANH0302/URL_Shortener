package com.vanh.url_shortener_maven.repository;

import com.vanh.url_shortener_maven.model.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<Url,Integer> {
    Optional<Url> findByShortenURL(String shortenURL);
    Optional<Url> findByLongURL(String longUrl);
}
