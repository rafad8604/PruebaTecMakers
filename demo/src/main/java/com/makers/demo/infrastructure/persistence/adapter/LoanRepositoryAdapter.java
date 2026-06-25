package com.makers.demo.infrastructure.persistence.adapter;

import com.makers.demo.domain.model.Loan;
import com.makers.demo.domain.repository.LoanRepository;
import com.makers.demo.infrastructure.persistence.entity.LoanEntity;
import com.makers.demo.infrastructure.persistence.entity.UserEntity;
import com.makers.demo.infrastructure.persistence.jpa.LoanJpaRepository;
import com.makers.demo.infrastructure.persistence.jpa.UserJpaRepository;
import com.makers.demo.infrastructure.persistence.mapper.LoanMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class LoanRepositoryAdapter implements LoanRepository {

    private final LoanJpaRepository loanJpaRepository;
    private final UserJpaRepository userJpaRepository;
    private final LoanMapper loanMapper;

    public LoanRepositoryAdapter(LoanJpaRepository loanJpaRepository,
                                 UserJpaRepository userJpaRepository,
                                 LoanMapper loanMapper) {
        this.loanJpaRepository = loanJpaRepository;
        this.userJpaRepository = userJpaRepository;
        this.loanMapper = loanMapper;
    }

    @Override
    public Loan save(Loan loan) {
        LoanEntity entity = new LoanEntity();
        entity.setId(loan.getId());
        entity.setAmount(loan.getAmount());
        entity.setTermMonths(loan.getTermMonths());
        entity.setStatus(loan.getStatus());
        entity.setRejectionReason(loan.getRejectionReason());
        entity.setRequestedAt(loan.getRequestedAt());
        entity.setReviewedAt(loan.getReviewedAt());

        // Usamos getReferenceById para evitar entidades desconectadas
        UserEntity userRef = userJpaRepository.getReferenceById(loan.getUser().getId());
        entity.setUser(userRef);

        if (loan.getReviewedBy() != null) {
            UserEntity reviewerRef = userJpaRepository.getReferenceById(loan.getReviewedBy().getId());
            entity.setReviewedBy(reviewerRef);
        }

        LoanEntity saved = loanJpaRepository.save(entity);
        loan.setId(saved.getId());
        return loan;
    }

    @Override
    public Optional<Loan> findById(Long id) {
        return loanJpaRepository.findById(id).map(loanMapper::toDomain);
    }

    @Override
    public List<Loan> findByUserId(Long userId) {
        return loanJpaRepository.findByUserId(userId).stream()
                .map(loanMapper::toDomain)
                .toList();
    }

    @Override
    public List<Loan> findAll() {
        return loanJpaRepository.findAll().stream()
                .map(loanMapper::toDomain)
                .toList();
    }
}
