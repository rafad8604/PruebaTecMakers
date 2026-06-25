package com.makers.demo.application.usecase.loan;

import com.makers.demo.application.dto.response.LoanResponseDTO;
import com.makers.demo.domain.enums.UserRole;
import com.makers.demo.domain.model.Loan;
import com.makers.demo.domain.repository.LoanRepository;
import com.makers.demo.exception.BusinessException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetLoanByIdUseCase {

    private final LoanRepository loanRepository;

    public GetLoanByIdUseCase(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Cacheable(cacheNames = "loan-by-id", key = "#loanId + '-' + #currentUserId")
    @Transactional(readOnly = true)
    public LoanResponseDTO execute(Long loanId, Long currentUserId, UserRole currentRole) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new BusinessException("Préstamo no encontrado", HttpStatus.NOT_FOUND));

        if (currentRole == UserRole.USER && !loan.getUser().getId().equals(currentUserId)) {
            throw new BusinessException("No tienes permiso para ver este préstamo", HttpStatus.FORBIDDEN);
        }

        return LoanResponseDTO.from(loan);
    }
}