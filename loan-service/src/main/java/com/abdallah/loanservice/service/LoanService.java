package com.abdallah.loanservice.service;

import com.abdallah.loanservice.dto.BookLoanRequest;
import com.abdallah.loanservice.entity.Loan;
import com.abdallah.loanservice.repository.LoanRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Service class for processing book loan operations.
 * <p>
 * Handles the business logic for creating new loans, tracking due dates,
 * and processing book returns.
 * </p>
 */
@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository repository;

    /**
     * Fetches all loan records.
     * @return A list of all {@link Loan} entities.
     */
    public List<Loan> getAll() {
        return repository.findAll();
    }

    /**
     * Retrieves a loan record by its ID.
     * @param id The ID of the loan.
     * @return The {@link Loan} entity, or {@code null} if not found.
     */
    public Loan getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * Creates a new loan record.
     * <p>
     * If no due date is provided in the request, it defaults to 14 days
     * from the current date.
     * </p>
     * @param loan The {@link BookLoanRequest} containing borrow details.
     * @return The persisted {@link Loan} entity.
     */
    public Loan create(@NonNull BookLoanRequest loan) {

        if (loan.getDueDate() == null) {
            loan.setDueDate(LocalDate.now().plusDays(14));
        }

        return repository.save(Loan.builder()
                .memberId(loan.getMemberId())
                .bookId(loan.getBookId())
                .dueDate(loan.getDueDate())
                .status("BORROWED")
                .build());
    }

    /**
     * Processes the return of a book by updating the status and return date.
     * @param id The ID of the loan to close.
     * @return The updated {@link Loan} entity, or {@code null} if not found.
     */
    public Loan returnBook(Long id) {

        Loan loan = repository.findById(id).orElse(null);
        if (loan == null) return null;

        loan.setReturnDate(LocalDate.now());
        loan.setStatus("RETURNED");

        return repository.save(loan);
    }

    /**
     * Removes a loan record from the system.
     * @param id The ID of the loan to delete.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }
}