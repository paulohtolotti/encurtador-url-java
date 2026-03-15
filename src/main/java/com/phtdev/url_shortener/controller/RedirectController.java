package com.phtdev.url_shortener.controller;

import com.phtdev.url_shortener.dto.UrlDTO;
import com.phtdev.url_shortener.service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
public class RedirectController {

    private final UrlService service;

    public RedirectController(UrlService service) {
        this.service = service;
    }

    @GetMapping(value = "/{urlHash}")
    public ResponseEntity<Void> redirect(@PathVariable String urlHash) {
        UrlDTO dto = service.findByshortenedUrl(urlHash);
        System.out.println("Redirect to: " + dto.url());
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(dto.url()))
                .build();
    }
}
