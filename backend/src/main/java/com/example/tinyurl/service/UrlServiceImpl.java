package com.example.tinyurl.service;

import com.example.tinyurl.repository.UrlRepository;
import com.example.tinyurl.model.UrlMapping;
import com.example.tinyurl.util.Base62Encoder;
import com.example.tinyurl.exception.UrlNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.data.redis.core.RedisTemplate;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UrlServiceImpl implements UrlService {
    private final UrlRepository repository;
    private final RedisTemplate<String, String> redisTemplate;

    public UrlServiceImpl(UrlRepository repository, RedisTemplate<String, String> redisTemplate) {
        this.repository = repository;
        this.redisTemplate = redisTemplate;
    }

    private static final String PREFIX = "tiny:";

    @Override
    public String createShortUrl(String originalUrl) {

        Optional<UrlMapping> existing =
                repository.findByOriginalUrl(originalUrl);

        if (existing.isPresent()) {
            return existing.get().getShortCode();
        }

        UrlMapping mapping = UrlMapping.builder()
                .originalUrl(originalUrl)
                .createdAt(LocalDateTime.now())
                .build();

        mapping = repository.save(mapping);

        String shortCode = Base62Encoder.encode(mapping.getId());

        mapping.setShortCode(shortCode);
        repository.save(mapping);

        redisTemplate.opsForValue()
                .set(PREFIX + shortCode, originalUrl);

        return shortCode;
    }

    @Override
    public String getOriginalUrl(String shortCode) {

        String key = PREFIX + shortCode;

        String cached = redisTemplate.opsForValue().get(key);

        if (cached != null) {
            return cached;
        }

        UrlMapping mapping = repository.findByShortCode(shortCode)
                .orElseThrow(UrlNotFoundException::new);

        redisTemplate.opsForValue().set(key, mapping.getOriginalUrl());

        return mapping.getOriginalUrl();

    }

}
