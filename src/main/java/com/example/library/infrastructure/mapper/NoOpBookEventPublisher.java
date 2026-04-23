package com.example.library.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.example.library.application.BookCreatedEvent;
import com.example.library.application.BookEventPublisher;

@Component
public class NoOpBookEventPublisher implements BookEventPublisher {
    @Override
    public void publish(BookCreatedEvent event) {
        // Intentionally no-op for now.
    }
}
