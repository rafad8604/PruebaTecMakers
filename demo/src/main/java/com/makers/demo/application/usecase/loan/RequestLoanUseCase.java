package com.makers.demo.application.usecase.loan;

import com.makers.demo.application.dto.request.LoanRequestDTO;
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
public class RequestLoanUseCase {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;

    public RequestLoanUseCase(LoanRepository loanRepository, UserRepository userRepository) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public LoanResponseDTO execute(Long userId, LoanRequestDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("Usuario no encontrado", HttpStatus.NOT_FOUND));

        Loan loan = new Loan();
        loan.setUser(user);
        loan.setAmount(dto.amount());
        loan.setTermMonths(dto.termMonths());
        loan.setStatus(LoanStatus.PENDIENTE);
        loan.setRequestedAt(LocalDateTime.now());

        return LoanResponseDTO.from(loanRepository.save(loan));
    }
}