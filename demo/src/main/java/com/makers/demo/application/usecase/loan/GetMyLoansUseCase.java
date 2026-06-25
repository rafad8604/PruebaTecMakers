package com.makers.demo.application.usecase.loan;

import com.makers.demo.application.dto.response.LoanResponseDTO;
import com.makers.demo.domain.repository.LoanRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GetMyLoansUseCase {

    private final LoanRepository loanRepository;

    public GetMyLoansUseCase(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Cacheable(cacheNames = "loans-by-user", key = "#userId")
    @Transactional(readOnly = true)
    public List<LoanResponseDTO> execute(Long userId) {
        return loanRepository.findByUserId(userId).stream()
                .map(LoanResponseDTO::from)
                .toList();
    }
}