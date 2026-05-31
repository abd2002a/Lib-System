package com.abdallah.memberservice.controller;

import com.abdallah.memberservice.dto.CreateMemberRequest;
import com.abdallah.memberservice.entity.Member;
import com.abdallah.memberservice.sevrice.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing library member accounts.
 * <p>
 * Provides endpoints for administrative operations such as registering new members,
 * retrieving account details, updating profiles, and removing inactive members.
 * </p>
 */
@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService service;

    /**
     * Retrieves a list of all library members.
     * @return A list of {@link Member} entities.
     */
    @GetMapping
    public List<Member> getAll() {
        return service.getAll();
    }

    /**
     * Retrieves a single member's profile by their unique ID.
     * @param id The ID of the member.
     * @return The {@link Member} object.
     */
    @GetMapping("/{id}")
    public Member getById(@PathVariable Long id) {
        return service.getById(id);
    }

    /**
     * Registers a new library member.
     * @param member The {@link CreateMemberRequest} containing member registration data.
     * @return The created {@link Member} entity.
     */
    @PostMapping
    public Member create(@RequestBody CreateMemberRequest member) {
        return service.create(member);
    }

    /**
     * Updates an existing member's information.
     * @param id The ID of the member to update.
     * @param member The {@link Member} object containing updated details.
     * @return The updated {@link Member} entity.
     */
    @PutMapping("/{id}")
    public Member update(@PathVariable Long id, @RequestBody Member member) {
        return service.update(id, member);
    }

    /**
     * Removes a member from the system.
     * @param id The ID of the member to delete.
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}