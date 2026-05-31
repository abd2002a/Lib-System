package com.abdallah.memberservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Persistence entity representing a Library Member.
 * <p>
 * This class maps to the {@code members} table and holds personal contact
 * information, account status, and registration metadata.
 * </p>
 */
@Entity
@Table(name = "members")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Member {

    /**
     * Unique identifier for the member record.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The full name of the member.
     */
    private String name;

    /**
     * The unique email address used for member identification and contact.
     */
    private String email;

    /**
     * The contact phone number for the member.
     */
    private String phone;

    /**
     * The registered physical address of the member.
     */
    private String address;

    /**
     * The current status of the member account (e.g., "ACTIVE", "SUSPENDED").
     */
    private String status;

    /**
     * The timestamp of when the member record was created.
     */
    private LocalDateTime createdAt;

    /**
     * JPA Lifecycle hook to initialize the creation timestamp and default status.
     */
    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = "ACTIVE";
        }
    }
}