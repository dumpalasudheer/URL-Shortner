package com.urlshortener.service;

import com.urlshortener.model.Url;
import com.urlshortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repository;

    public String shortenUrl(String originalUrl) throws Exception {
        String shortCode = UUID.randomUUID().toString().substring(0, 6);

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(shortCode);
        url.setClickCount(0);

        repository.save(url);
        return shortCode;
    }

    public String getOriginalUrl(String shortCode) throws Exception {
        Url url = repository.findByShortCode(shortCode);
        if (url != null) {
            repository.incrementClick(shortCode);
            return url.getOriginalUrl();
        }
        return null;
    }
}
