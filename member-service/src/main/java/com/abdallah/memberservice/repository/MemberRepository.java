package com.abdallah.memberservice.repository;

import com.abdallah.memberservice.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing {@link Member} persistence operations.
 * <p>
 * This interface extends {@link JpaRepository}, providing comprehensive CRUD
 * functionality and pagination for the {@code members} table.
 * </p>
 */
@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

}