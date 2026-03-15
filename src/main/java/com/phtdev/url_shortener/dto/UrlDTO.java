package com.phtdev.url_shortener.dto;

public record UrlDTO(Long id, String url)
{
    public Long  getId() {
        return id;
    }
}
