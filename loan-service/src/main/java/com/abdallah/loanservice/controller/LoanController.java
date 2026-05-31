package com.abdallah.loanservice.controller;

import com.abdallah.loanservice.dto.BookLoanRequest;
import com.abdallah.loanservice.entity.Loan;
import com.abdallah.loanservice.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing library loan operations.
 * <p>
 * This controller exposes endpoints to facilitate borrowing, returning,
 * and tracking the status of book loans within the system.
 * </p>
 */
@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService service;

    /**
     * Retrieves all loan records.
     * @return A list of all {@link Loan} entities.
     */
    @GetMapping
    public List<Loan> getAll() {
        return service.getAll();
    }

    /**
     * Retrieves a specific loan record by its ID.
     * @param id The unique identifier of the loan.
     * @return The {@link Loan} entity.
     */
    @GetMapping("/{id}")
    public Loan getById(@PathVariable Long id) {
        return service.getById(id);
    }

    /**
     * Creates a new book loan request.
     * @param bookLoanRequest The DTO containing loan details (e.g., userId, bookId).
     * @return The created {@link Loan} entity.
     */
    @PostMapping
    public Loan create(@RequestBody BookLoanRequest bookLoanRequest) {
        return service.create(bookLoanRequest);
    }

    /**
     * Processes the return of a borrowed book.
     * @param id The unique identifier of the loan to be marked as returned.
     * @return The updated {@link Loan} entity.
     */
    @PutMapping("/return/{id}")
    public Loan returnBook(@PathVariable Long id) {
        return service.returnBook(id);
    }

    /**
     * Deletes a loan record from the system.
     * @param id The unique identifier of the loan to remove.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}