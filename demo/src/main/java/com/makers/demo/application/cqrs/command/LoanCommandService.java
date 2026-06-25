package com.makers.demo.application.cqrs.command;

import com.makers.demo.application.dto.request.LoanRequestDTO;
import com.makers.demo.application.dto.response.LoanResponseDTO;
import com.makers.demo.application.usecase.loan.ApproveLoanUseCase;
import com.makers.demo.application.usecase.loan.RejectLoanUseCase;
import com.makers.demo.application.usecase.loan.RequestLoanUseCase;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

@Service
public class LoanCommandService {

    private final RequestLoanUseCase requestLoanUseCase;
    private final ApproveLoanUseCase approveLoanUseCase;
    private final RejectLoanUseCase rejectLoanUseCase;

    public LoanCommandService(RequestLoanUseCase requestLoanUseCase,
                              ApproveLoanUseCase approveLoanUseCase,
                              RejectLoanUseCase rejectLoanUseCase) {
        this.requestLoanUseCase = requestLoanUseCase;
        this.approveLoanUseCase = approveLoanUseCase;
        this.rejectLoanUseCase = rejectLoanUseCase;
    }

    @Caching(evict = {
            @CacheEvict(cacheNames = "loan-by-id", allEntries = true),
            @CacheEvict(cacheNames = "loans-by-user", allEntries = true),
            @CacheEvict(cacheNames = "all-loans", allEntries = true)
    })
    public LoanResponseDTO handle(CreateLoanCommand cmd) {
        LoanRequestDTO dto = new LoanRequestDTO(cmd.amount(), cmd.termMonths());
        return requestLoanUseCase.execute(cmd.userId(), dto);
    }

    @Caching(evict = {
            @CacheEvict(cacheNames = "loan-by-id", allEntries = true),
            @CacheEvict(cacheNames = "loans-by-user", allEntries = true),
            @CacheEvict(cacheNames = "all-loans", allEntries = true)
    })
    public LoanResponseDTO handle(ApproveLoanCommand cmd) {
        return approveLoanUseCase.execute(cmd.loanId(), cmd.adminId());
    }

    @Caching(evict = {
            @CacheEvict(cacheNames = "loan-by-id", allEntries = true),
            @CacheEvict(cacheNames = "loans-by-user", allEntries = true),
            @CacheEvict(cacheNames = "all-loans", allEntries = true)
    })
    public LoanResponseDTO handle(RejectLoanCommand cmd) {
        return rejectLoanUseCase.execute(cmd.loanId(), cmd.adminId(), cmd.reason());
    }
}
