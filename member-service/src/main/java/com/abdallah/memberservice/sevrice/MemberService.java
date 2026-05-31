package com.abdallah.memberservice.sevrice;

import com.abdallah.memberservice.dto.CreateMemberRequest;
import com.abdallah.memberservice.entity.Member;
import com.abdallah.memberservice.repository.MemberRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for managing library member business logic.
 * <p>
 * Acts as the intermediary between the Controller and the {@link MemberRepository},
 * handling member registration, profile updates, and data retrieval.
 * </p>
 */
@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository repository;

    /**
     * Retrieves all registered library members.
     * @return A list of all {@link Member} entities.
     */
    public List<Member> getAll() {
        return repository.findAll();
    }

    /**
     * Retrieves a specific member by their unique ID.
     * @param id The ID of the member.
     * @return The {@link Member} entity, or {@code null} if not found.
     */
    public Member getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    /**
     * Registers a new member in the library system.
     * <p>
     * Initializes the member with an "ACTIVE" status.
     * </p>
     * @param member The {@link CreateMemberRequest} containing member details.
     * @return The persisted {@link Member} entity.
     */
    public Member create(@NonNull CreateMemberRequest member) {
        return repository.save(Member.builder()
                .name(member.getName())
                .phone(member.getPhone())
                .address(member.getAddress())
                .email(member.getEmail())
                .status("ACTIVE")
                .build());
    }

    /**
     * Updates the information of an existing library member.
     * @param id The ID of the member to update.
     * @param updated A {@link Member} object containing the new field values.
     * @return The updated {@link Member} entity, or {@code null} if not found.
     */
    public Member update(Long id, Member updated) {
        Member existing = repository.findById(id).orElse(null);

        if (existing == null) return null;

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setAddress(updated.getAddress());
        existing.setStatus(updated.getStatus());

        return repository.save(existing);
    }

    /**
     * Removes a member from the library system.
     * @param id The ID of the member to delete.
     */
    public void delete(Long id) {
        repository.deleteById(id);
    }
}