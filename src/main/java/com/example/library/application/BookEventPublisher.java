package com.example.library.application;

public interface BookEventPublisher {
    void publish(BookCreatedEvent event);
}
