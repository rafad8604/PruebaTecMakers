package com.makers.demo.application.dto.response;

import com.makers.demo.domain.model.Loan;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record LoanResponseDTO(
        Long id,
        BigDecimal amount,
        Integer termMonths,
        String status,
        String rejectionReason,
        LocalDateTime requestedAt,
        LocalDateTime reviewedAt,
        Long userId,
        String userEmail
) {

    public static LoanResponseDTO from(Loan loan) {
        return new LoanResponseDTO(
                loan.getId(),
                loan.getAmount(),
                loan.getTermMonths(),
                loan.getStatus().name(),
                loan.getRejectionReason(),
                loan.getRequestedAt(),
                loan.getReviewedAt(),
                loan.getUser().getId(),
                loan.getUser().getEmail()
        );
    }
}
