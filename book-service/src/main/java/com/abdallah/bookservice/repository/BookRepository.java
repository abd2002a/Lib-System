package com.abdallah.bookservice.repository;

import com.abdallah.bookservice.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing {@link Book} persistence operations.
 * <p>
 * This interface extends {@link JpaRepository}, providing standard CRUD operations
 * (Create, Read, Update, Delete) and pagination/sorting capabilities for the
 * {@code books} database table out of the box.
 * </p>
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}