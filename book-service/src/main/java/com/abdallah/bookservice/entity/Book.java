package com.abdallah.bookservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Persistence entity representing a Book in the library system.
 * <p>
 * This class maps to the {@code books} table in the database and includes
 * automatic auditing for creation and update timestamps, as well as
 * default logic for managing available inventory.
 * </p>
 */
@Entity
@Table(name = "books")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Book {

    /**
     * Unique identifier for the book.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The title of the book.
     */
    private String title;

    /**
     * The author of the book.
     */
    private String author;

    /**
     * The unique ISBN (International Standard Book Number) identifier.
     */
    private String isbn;

    /**
     * The category or genre of the book.
     */
    private String genre;

    /**
     * The total number of copies owned by the library.
     */
    private Integer totalCopies;

    /**
     * The number of copies currently available for loan.
     */
    private Integer availableCopies;

    /**
     * The timestamp indicating when the record was first created.
     */
    private LocalDateTime createdAt;

    /**
     * The timestamp indicating when the record was last modified.
     */
    private LocalDateTime updatedAt;

    /**
     * JPA Lifecycle hook called before the entity is inserted into the database.
     * <p>
     * Initializes {@code createdAt} and {@code updatedAt} timestamps.
     * Additionally, if {@code availableCopies} is not explicitly set, it defaults
     * to the value of {@code totalCopies}.
     * </p>
     */
    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();

        if (this.availableCopies == null) {
            this.availableCopies = this.totalCopies;
        }
    }

    /**
     * JPA Lifecycle hook called before the entity is updated in the database.
     * <p>
     * Refreshes the {@code updatedAt} timestamp to the current time.
     * </p>
     */
    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

}