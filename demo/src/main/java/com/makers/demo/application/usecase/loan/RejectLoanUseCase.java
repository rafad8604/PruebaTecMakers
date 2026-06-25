package com.makers.demo.application.usecase.loan;

import com.makers.demo.application.dto.response.LoanResponseDTO;
import com.makers.demo.domain.enums.LoanStatus;
import com.makers.demo.domain.model.Loan;
import com.makers.demo.domain.model.User;
import com.makers.demo.domain.repository.LoanRepository;
import com.makers.demo.domain.repository.UserRepository;
import com.makers.demo.exception.BusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class RejectLoanUseCase {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;

    public RejectLoanUseCase(LoanRepository loanRepository, UserRepository userRepository) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public LoanResponseDTO execute(Long loanId, Long adminId, String rejectionReason) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new BusinessException("Préstamo no encontrado", HttpStatus.NOT_FOUND));

        if (loan.getStatus() != LoanStatus.PENDIENTE) {
            throw new BusinessException(
                    "Solo se pueden rechazar préstamos en estado PENDIENTE", HttpStatus.BAD_REQUEST);
        }

        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new BusinessException("Administrador no encontrado", HttpStatus.NOT_FOUND));

        loan.setStatus(LoanStatus.RECHAZADO);
        loan.setRejectionReason(rejectionReason);
        loan.setReviewedAt(LocalDateTime.now());
        loan.setReviewedBy(admin);

        return LoanResponseDTO.from(loanRepository.save(loan));
    }
}