package com.phtdev.url_shortener.controller;

import com.phtdev.url_shortener.dto.UrlDTO;
import com.phtdev.url_shortener.service.UrlService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.net.URI;


@RestController
@RequestMapping(value = "/shorten-url")
public class UrlController {

    private final UrlService service;

    public UrlController(UrlService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UrlDTO> shortenUrl (@RequestBody UrlDTO url) {
        url = service.create(url);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(url.getId()).toUri();
        return ResponseEntity.created(uri).body(url);
    }
}
