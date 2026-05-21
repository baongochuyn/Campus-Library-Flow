package com.example.loan.service;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "catalog-service", url = "${catalog.url}")
public interface CatalogClient {

    @GetMapping("/internal/books/{bookId}/availability")
    AvailabilityResponse getAvailability(@PathVariable UUID bookId);

    @PutMapping("/internal/books/{bookId}/decrement")
    void decrement(@PathVariable UUID bookId);

    @PutMapping("/internal/books/{bookId}/increment")
    void increment(@PathVariable UUID bookId);

    record AvailabilityResponse(boolean available, int stock) {
    }
}
