package com.phtdev.url_shortener.entities;

import io.seruco.encoding.base62.Base62;
import jakarta.persistence.*;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.LocalDate;

@Entity
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String originalUrl;
    @Column(unique = true)
    private String shortenedUrl;
    private LocalDate expireDate;

    public Url() {}

    public Url(Long id, String originalUrl, String shortenedUrl, LocalDate expireDate) {
        this.id = id;
        this.originalUrl = originalUrl;
        this.shortenedUrl = shortenedUrl;
        this.expireDate = expireDate;
    }

    public Url(String originalUrl) {
        this.originalUrl = originalUrl;
        this.expireDate = LocalDate.now().plusWeeks(1);
    }

    public Long getId() {
        return id;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public String getShortenedUrl() {
        return shortenedUrl;
    }

    /**
     * Encurta uma URL usando BASE 32
     */
    public void shorten() {
        Base62 base62 = Base62.createInstance();
        String encodedUrl = new String(base62.encode(originalUrl.getBytes(StandardCharsets.UTF_8)));

        this.shortenedUrl = generateSecureRandomShortnedUrl(encodedUrl);
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(expireDate) ? true : false;
    }

    /**
     * Gera uma String aleatória para encurtar a URL.
     * Usado para permitir que dois sites iguais possam ser cadastrados sem gerar conflito
     * de URL encuratada.
     * @param encodedUrl URL original em Base62
     * @return nova URL
     */
    private String generateSecureRandomShortnedUrl(String encodedUrl) {
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int size = encodedUrl.length();

        for(int i = 0; i < 10; i++) {
            sb.append(encodedUrl.charAt(secureRandom.nextInt(size)));
        }

        return sb.toString();
    }
    @Override
    public String toString() {
        return "Url{" +
                "id=" + id +
                ", originalUrl='" + originalUrl + '\'' +
                ", shortenedUrl='" + shortenedUrl + '\'' +
                ", expireDate=" + expireDate +
                '}';
    }
}
