package com.abdallah.loanservice.repository;

import com.abdallah.loanservice.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing {@link Loan} persistence operations.
 * <p>
 * This interface provides full CRUD capabilities for the {@code loans} table,
 * leveraging Spring Data JPA to handle data access logic for book loan transactions.
 * </p>
 */
@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
}