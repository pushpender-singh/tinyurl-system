package com.example.tinyurl.controller;

import com.example.tinyurl.service.UrlService;
import com.example.tinyurl.dto.ShortenRequest;
import com.example.tinyurl.dto.ShortenResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;

import java.net.URI;

@CrossOrigin(origins = "*")
@RestController
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/api/shorten")
    public ShortenResponse shorten(@RequestBody ShortenRequest request) {

        String code = urlService.createShortUrl(request.getUrl());

        return new ShortenResponse("http://localhost:8080/" + code);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {

        String url = urlService.getOriginalUrl(shortCode);

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(url));

        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

    @GetMapping("/api/original/{shortCode}")
    public ResponseEntity<String> getOriginal(@PathVariable String shortCode) {
        String url = urlService.getOriginalUrl(shortCode);
        return ResponseEntity.ok(url);
    }

}
