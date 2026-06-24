package com.urlshortener.controller;

import com.urlshortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/url")
public class UrlController {

    @Autowired
    private UrlService service;

    @PostMapping("/shorten")
    public ResponseEntity<String> shorten(@RequestBody String originalUrl) throws Exception {
        String shortCode = service.shortenUrl(originalUrl);
        return ResponseEntity.ok("http://localhost:8080/api/url/" + shortCode);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirect(@PathVariable String shortCode) throws Exception {
        String originalUrl = service.getOriginalUrl(shortCode);

        if (originalUrl != null) {
            return ResponseEntity.status(302).location(URI.create(originalUrl)).build();
        }
        return ResponseEntity.notFound().build();
    }
}
