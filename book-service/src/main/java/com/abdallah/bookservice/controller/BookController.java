package com.abdallah.bookservice.controller;

import com.abdallah.bookservice.dto.CreateBookRequest;
import com.abdallah.bookservice.entity.Book;
import com.abdallah.bookservice.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing books.
 *
 * <p>This controller exposes CRUD endpoints for the Book service.
 * It acts as the entry point for all HTTP requests related to books
 * and delegates business logic to {@link BookService}.</p>
 *
 * Base URL: <code>/books</code>
 *
 * Responsibilities:
 * <ul>
 *     <li>Retrieve all books</li>
 *     <li>Retrieve a book by ID</li>
 *     <li>Create new books</li>
 *     <li>Update existing books</li>
 *     <li>Delete books</li>
 * </ul>
 */
@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    /**
     * Retrieves all books in the system.
     *
     * @return list of all books
     */
    @GetMapping
    public List<Book> getAll() {
        return service.getAll();
    }

    /**
     * Retrieves a single book by its ID.
     *
     * @param id the ID of the book
     * @return the requested book
     */
    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id) {
        return service.getById(id);
    }

    /**
     * Creates a new book entry.
     *
     * @param book request payload containing book details
     * @return the created book entity
     */
    @PostMapping
    public Book create(@RequestBody CreateBookRequest book) {
        return service.create(book);
    }

    /**
     * Updates an existing book.
     *
     * @param id the ID of the book to update
     * @param book updated book data
     * @return the updated book entity
     */
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id,@RequestBody CreateBookRequest book) {
        return service.update(id, book);
    }

    /**
     * Deletes a book by its ID.
     *
     * @param id the ID of the book to delete
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}