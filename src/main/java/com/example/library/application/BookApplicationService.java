package com.example.library.application;

import com.example.library.domain.Book;
import com.example.library.domain.BookAlreadyExistsException;
import com.example.library.domain.BookNotFoundException;
import com.example.library.web.dto.BookResponse;
import com.example.library.web.dto.CreateBookRequest;
import com.example.library.web.dto.UpdateBookRequest;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class BookApplicationService {
    
    private final BookRepository  bookRepository;
    private final BookMapper      bookMapper;
    private final BookEventPublisher eventPublisher;

    public BookApplicationService(
            BookRepository bookRepository,
            BookMapper bookMapper,
            BookEventPublisher eventPublisher) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
        this.eventPublisher = eventPublisher;
    }

    /**
     * @param request
     * @return
     */
    public BookResponse create(CreateBookRequest request) {
        // Vérification de l'unicité de l'ISBN (règle métier)
        if (bookRepository.existsByIsbn(request.isbn())) {
            throw new BookAlreadyExistsException(request.isbn());
        }

        // Création de l'entité domaine
        Book book = new Book(
            UUID.randomUUID(),
            request.title(),
            request.author(),
            request.stock(),
            request.isbn()
        );

        // Persistance via le port
        bookRepository.save(book);

        // Événement domaine (optionnel à ce stade)
        eventPublisher.publish(new BookCreatedEvent(book.getId()));

        return bookMapper.toResponse(book);
    }

    public BookResponse findById(UUID id) {
        return bookRepository.findById(id)
            .map(bookMapper::toResponse)
            .orElseThrow(() -> new BookNotFoundException(id));
    }

    public List<BookResponse> findAll() {
        return bookRepository.findAll()
                .stream()
                .map(bookMapper::toResponse)
                .toList();
    }

    public BookResponse update(UUID id, UpdateBookRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        book.updateDetails(request.title(), request.author(), request.stock());
        bookRepository.save(book);
        return bookMapper.toResponse(book);
    }

    public void delete(UUID id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        bookRepository.deleteById(book.getId());
    }
}
