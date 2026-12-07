
package com.example.urlshortner.dto;

import java.time.LocalDateTime;

public class UrlResponse {

    private String originalUrl;
    private String shortUrl;
    private String shortCode;
    private Long visitCount;
    private LocalDateTime createdAt;

    public UrlResponse(
            String originalUrl,
            String shortUrl,
            String shortCode,
            Long visitCount,
            LocalDateTime createdAt) {

        this.originalUrl = originalUrl;
        this.shortUrl = shortUrl;
        this.shortCode = shortCode;
        this.visitCount = visitCount;
        this.createdAt = createdAt;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public String getShortUrl() {
        return shortUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public Long getVisitCount() {
        return visitCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
