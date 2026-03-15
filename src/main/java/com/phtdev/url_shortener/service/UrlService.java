package com.phtdev.url_shortener.service;

import com.phtdev.url_shortener.dto.UrlDTO;
import com.phtdev.url_shortener.entities.Url;
import com.phtdev.url_shortener.repositories.UrlRepository;
import com.phtdev.url_shortener.service.exceptions.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UrlService {

    private final UrlRepository repository;
    private final String HOST = "localhost:8080/";

    public UrlService(UrlRepository repository) {
        this.repository = repository;
    }

    public UrlDTO create(UrlDTO urlDTO) {

        //Fluxo: criar entidade -> salvar dados -> gerar o short -> salvar e retornar o DTO
        Url entity = new Url(urlDTO.url());
        entity.shorten();
        entity = repository.save(entity);
        String finalUrl = HOST + entity.getShortenedUrl();

        return new UrlDTO(entity.getId(), finalUrl);
    }

    public UrlDTO findByshortenedUrl(String shortenedUrl) throws EntityNotFoundException {
        Url url = repository.findByshortenedUrl(shortenedUrl).orElseThrow(
                () -> new EntityNotFoundException(shortenedUrl  + " not registered")
        );

        return new UrlDTO(url.getId(), url.getOriginalUrl());
    }
}
