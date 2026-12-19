package com.abdallah.loanservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/**
 * The part of the Member service response that the Loan service needs.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MemberDto {
    private Long id;
    private String name;
    private String status;
}
