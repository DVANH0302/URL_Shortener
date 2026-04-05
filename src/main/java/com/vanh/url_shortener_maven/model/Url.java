package com.vanh.url_shortener_maven.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String shortenURL;

    private String longURL;

    public Url(Long id, String shortenURL, String longURL) {
        this.id = id;
        this.shortenURL = shortenURL;
        this.longURL = longURL;
    }

    private Url(Builder builder) {
        setLongURL(builder.longURL);
    }

    public Url() {

    }

    public Long getId() {
        return id;
    }


    public String getShortenURL() {
        return shortenURL;
    }

    public void setShortenURL(String shortenURL) {
        this.shortenURL = shortenURL;
    }

    public String getLongURL() {
        return longURL;
    }

    public void setLongURL(String longURL) {
        this.longURL = longURL;
    }


    public static final class Builder {
        private String longURL;

        private Builder() {
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        public Builder longURL(String val) {
            longURL = val;
            return this;
        }

        public Url build() {
            return new Url(this);
        }
    }

    @Override
    public String toString() {
        return "Url{" +
                "id=" + id +
                ", shortenURL='" + shortenURL + '\'' +
                ", longURL='" + longURL + '\'' +
                '}';
    }
}
