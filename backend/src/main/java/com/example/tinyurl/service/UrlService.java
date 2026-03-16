
package com.example.tinyurl.service;

public interface UrlService {

    String createShortUrl(String originalUrl);

    String getOriginalUrl(String shortCode);

}
