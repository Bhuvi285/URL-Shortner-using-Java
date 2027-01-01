
package com.urlshortener.backend.service;

import com.urlshortener.backend.entity.UrlMapping;
import com.urlshortener.backend.repository.UrlMappingRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UrlMappingService {

    private final UrlMappingRepository urlMappingRepository;

    //Constructor Injection
    public UrlMappingService(UrlMappingRepository urlMappingRepository) {
        this.urlMappingRepository = urlMappingRepository;
    }

    // Save a URL mapping
    public UrlMapping saveUrlMapping(String shortCode, String originalUrl) {

        UrlMapping urlMapping = new UrlMapping(shortCode, originalUrl);

        return urlMappingRepository.save(urlMapping);
    }
    // Find a URL mapping using short code
    public Optional<UrlMapping> getUrlMapping(String shortCode) {
        return urlMappingRepository.findById(shortCode);
    }
}
