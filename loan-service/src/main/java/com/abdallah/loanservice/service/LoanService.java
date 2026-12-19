package com.abdallah.loanservice.service;

import com.abdallah.loanservice.dto.BookDto;
import com.abdallah.loanservice.dto.BookLoanRequest;
import com.abdallah.loanservice.dto.MemberDto;
import com.abdallah.loanservice.entity.Loan;
import com.abdallah.loanservice.repository.LoanRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

/**
 * Service class for processing book loan operations.
 * <p>
 * Besides saving the loan, it collaborates with the Member service (to check the member)
 * and with the Book service (to check and update the available copies) using REST calls.
 * </p>
 */
@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository repository;
    private final RestTemplate restTemplate;

    @Value("${book.service.url}")
    private String bookServiceUrl;

    @Value("${member.service.url}")
    private String memberServiceUrl;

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
     * Steps: (1) ask the Member service if the member exists and is ACTIVE,
     * (2) ask the Book service if a copy is available, (3) decrease the available copies,
     * (4) save the loan. If no due date is provided, it defaults to 14 days from today.
     * </p>
     * @param loan The {@link BookLoanRequest} containing borrow details.
     * @return The persisted {@link Loan} entity.
     */
    public Loan create(@NonNull BookLoanRequest loan) {

        try {
            MemberDto member = restTemplate.getForObject(
                    memberServiceUrl + "/members/" + loan.getMemberId(), MemberDto.class);

            if (member == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Member not found");
            }
            if (!"ACTIVE".equals(member.getStatus())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Member is not active");
            }

            BookDto book = restTemplate.getForObject(
                    bookServiceUrl + "/books/" + loan.getBookId(), BookDto.class);

            if (book == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
            }
            if (book.getAvailableCopies() == null || book.getAvailableCopies() <= 0) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "No available copies of this book");
            }

            book.setAvailableCopies(book.getAvailableCopies() - 1);
            restTemplate.put(bookServiceUrl + "/books/" + loan.getBookId(), book);

        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Book or Member service is not reachable");
        }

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
     * Processes the return of a book: gives the copy back to the Book service,
     * then updates the status and return date of the loan.
     * @param id The ID of the loan to close.
     * @return The updated {@link Loan} entity, or {@code null} if not found.
     */
    public Loan returnBook(Long id) {

        Loan loan = repository.findById(id).orElse(null);
        if (loan == null) return null;

        if ("RETURNED".equals(loan.getStatus())) {
            return loan;
        }

        try {
            BookDto book = restTemplate.getForObject(
                    bookServiceUrl + "/books/" + loan.getBookId(), BookDto.class);

            if (book != null) {
                book.setAvailableCopies(book.getAvailableCopies() + 1);
                restTemplate.put(bookServiceUrl + "/books/" + loan.getBookId(), book);
            }
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Book service is not reachable");
        }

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
