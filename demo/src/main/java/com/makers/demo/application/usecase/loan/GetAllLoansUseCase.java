package com.makers.demo.application.usecase.loan;

import com.makers.demo.application.dto.response.LoanResponseDTO;
import com.makers.demo.domain.repository.LoanRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GetAllLoansUseCase {

    private final LoanRepository loanRepository;

    public GetAllLoansUseCase(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Cacheable(cacheNames = "all-loans", key = "'all'")
    @Transactional(readOnly = true)
    public List<LoanResponseDTO> execute() {
        return loanRepository.findAll().stream()
                .map(LoanResponseDTO::from)
                .toList();
    }
}