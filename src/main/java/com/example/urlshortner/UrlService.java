
package com.example.urlshortner;

import com.example.urlshortner.dto.UrlRequest;
import com.example.urlshortner.dto.UrlResponse;
import com.example.urlshortner.entity.Url;
import com.example.urlshortner.repository.UrlRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UrlService {

    private final UrlRepository urlRepository;
    private final Base62Service base62Service;

    public UrlService(
            UrlRepository urlRepository,
            Base62Service base62Service) {

        this.urlRepository = urlRepository;
        this.base62Service = base62Service;
    }

    @Transactional
    public UrlResponse shortenUrl(UrlRequest request) {

        Url url = new Url();
        url.setOriginalUrl(request.getOriginalUrl());
        url.setVisitCount(0L);
        url.setActive(true);

        Url savedUrl = urlRepository.saveAndFlush(url);

        String shortCode = base62Service.encode(savedUrl.getId());

        savedUrl.setShortCode(shortCode);
        urlRepository.save(savedUrl);

        String shortUrl = "http://localhost:8080/" + shortCode;

        return new UrlResponse(
                savedUrl.getOriginalUrl(),
                shortUrl,
                shortCode,
                savedUrl.getVisitCount(),
                savedUrl.getCreatedAt()
        );
    }

    public String getOriginalUrl(String shortCode) {

        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Short URL not found"
                ));

        if (!Boolean.TRUE.equals(url.getActive())) {
            throw new ResponseStatusException(
                    HttpStatus.GONE,
                    "This short URL is inactive"
            );
        }

        return url.getOriginalUrl();
    }
}
