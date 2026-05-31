package com.abdallah.loanservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Persistence entity representing a book loan record.
 * <p>
 * This class tracks the relationship between a member and a book,
 * including due dates, return status, and historical timestamps.
 * </p>
 */
@Entity
@Table(name = "loans")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Loan {

    /**
     * Unique identifier for the loan record.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The ID of the book being borrowed.
     */
    private Long bookId;

    /**
     * The ID of the library member who borrowed the book.
     */
    private Long memberId;

    /**
     * The date the book was borrowed.
     */
    private LocalDate borrowDate;

    /**
     * The expected date for the book to be returned.
     */
    private LocalDate dueDate;

    /**
     * The actual date the book was returned; null if still currently borrowed.
     */
    private LocalDate returnDate;

    /**
     * The current status of the loan (e.g., "BORROWED", "RETURNED").
     */
    private String status;

    /**
     * The system timestamp indicating when the loan record was created.
     */
    private LocalDateTime createdAt;

    /**
     * JPA Lifecycle hook executed before the entity is first persisted.
     * <p>
     * Sets the {@code createdAt} timestamp, initializes the status to
     * "BORROWED" if not provided, and sets the {@code borrowDate}
     * to the current date if empty.
     * </p>
     */
    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();

        if (this.status == null) {
            this.status = "BORROWED";
        }

        if (this.borrowDate == null) {
            this.borrowDate = LocalDate.now();
        }
    }
}