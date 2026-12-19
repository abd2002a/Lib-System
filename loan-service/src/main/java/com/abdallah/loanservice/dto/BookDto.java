package com.abdallah.loanservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/**
 * The Book service message used by the Loan service (read the book, then update its copies).
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class BookDto {
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private String genre;
    private Integer totalCopies;
    private Integer availableCopies;
}
