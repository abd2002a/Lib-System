package com.abdallah.bookservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Data Transfer Object (DTO) representing a request to create a new book.
 * <p>
 * This class encapsulates the data required by the service layer or API
 * to register a new book in the system. It utilizes Lombok annotations
 * to automatically generate constructors, getters, and setters.
 * </p>
 */
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class CreateBookRequest {

    /**
     * The title of the book.
     */
    private String title;

    /**
     * The primary author of the book.
     */
    private String author;

    /**
     * The International Standard Book Number (ISBN).
     * Acts as a unique commercial book identifier.
     */
    private String isbn;

    /**
     * The genre or literary category of the book
     * (e.g., Fiction, Non-Fiction, Fantasy, Science).
     */
    private String genre;

    /**
     * The initial total number of copies being added to the inventory.
     */
    private Integer totalCopies;

    /**
     * the initial total number of available copies of specific book
     */
    private Integer availableCopies;
}