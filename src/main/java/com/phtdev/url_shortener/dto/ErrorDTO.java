package com.phtdev.url_shortener.dto;

import java.time.Instant;

public record ErrorDTO(Instant timestamp,
                       Integer status,
                       String error,
                       String path) {
}
