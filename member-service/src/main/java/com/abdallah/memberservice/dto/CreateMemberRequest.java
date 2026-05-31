package com.abdallah.memberservice.dto;

import lombok.*;

/**
 * Data Transfer Object (DTO) used to capture the details of a new library member.
 * <p>
 * This class is used in the {@code MemberController} to receive registration data
 * from clients, separating the request structure from the underlying
 * {@link com.abdallah.memberservice.entity.Member} database entity.
 * </p>
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateMemberRequest {

    /**
     * The full name of the library member.
     */
    private String name;

    /**
     * The email address for account communication and identification.
     */
    private String email;

    /**
     * The contact phone number for the member.
     */
    private String phone;

    /**
     * The physical address of the member.
     */
    private String address;

}