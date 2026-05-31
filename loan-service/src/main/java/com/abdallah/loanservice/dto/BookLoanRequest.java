package com.abdallah.loanservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Data Transfer Object (DTO) used to capture the details required to create a new book loan.
 * <p>
 * This object is passed from the client to the {@code LoanController} to
 * initiate the process of borrowing a book.
 * </p>
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BookLoanRequest {

    /**
     * The unique identifier of the book being requested.
     */
    private Long bookId;

    /**
     * The unique identifier of the library member requesting the loan.
     */
    private Long memberId;

    /**
     * The date by which the book is expected to be returned.
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-dd-M")
    private LocalDate dueDate;
}