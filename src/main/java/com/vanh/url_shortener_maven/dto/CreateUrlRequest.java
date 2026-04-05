package com.vanh.url_shortener_maven.dto;

import lombok.Data;

@Data
public class CreateUrlRequest {
    private String longUrl;
}
