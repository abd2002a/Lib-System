package com.abdallah.bookservice.service;

import com.abdallah.bookservice.dto.CreateBookRequest;
import com.abdallah.bookservice.entity.Book;
import com.abdallah.bookservice.repository.BookRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class responsible for handling business logic related to Book management.
 * <p>
 * This service acts as an intermediary between the Controller layer and the
 * {@link BookRepository}, providing CRUD operations for {@link Book} entities.
 * </p>
 */
@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    /**
     * Retrieves all books stored in the system.
     * * @return A list of all {@link Book} entities.
     */
    public List<Book> getAll() {
        return repository.findAll();
    }

    /**
     * Retrieves a book by its unique identifier.
     * * @param id The primary key of the book.
     * @return The {@link Book} if found; otherwise {@code null}.
     */
    public Book getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * Creates and persists a new book in the database.
     * <p>
     * If the request does not specify available copies, it defaults
     * to the total number of copies provided.
     * </p>
     * * @param request The data transfer object containing book details.
     * @return The persisted {@link Book} entity.
     */
    public Book create(@NonNull CreateBookRequest request) {

        if (request.getAvailableCopies() == null) {
            request.setAvailableCopies(request.getTotalCopies());
        }

        return repository.save(Book.builder()
                .title(request.getTitle())
                .isbn(request.getIsbn())
                .author(request.getAuthor())
                .genre(request.getGenre())
                .totalCopies(request.getTotalCopies())
                .availableCopies(request.getAvailableCopies())
                .build());
    }

    /**
     * Updates an existing book record.
     * * @param id The ID of the book to update.
     * @param updated A {@link Book} object containing the new data.
     * @return The updated {@link Book} entity, or {@code null} if not found.
     */
    public Book update(Long id, CreateBookRequest updated) {

        Book existing = repository.findById(id).orElse(null);

        if (existing == null) return null;

        existing.setTitle(updated.getTitle());
        existing.setAuthor(updated.getAuthor());
        existing.setIsbn(updated.getIsbn());
        existing.setGenre(updated.getGenre());
        existing.setTotalCopies(updated.getTotalCopies());
        existing.setAvailableCopies(updated.getAvailableCopies());

        return repository.save(existing);
    }

    /**
     * Deletes a book record from the database.
     * * @param id The ID of the book to remove.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }
}