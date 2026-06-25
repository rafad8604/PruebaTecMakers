package com.makers.demo.infrastructure.persistence.mapper;

import com.makers.demo.domain.model.Loan;
import com.makers.demo.infrastructure.persistence.entity.LoanEntity;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    private final UserMapper userMapper;

    public LoanMapper(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public Loan toDomain(LoanEntity entity) {
        Loan loan = new Loan();
        loan.setId(entity.getId());
        loan.setUser(userMapper.toDomain(entity.getUser()));
        loan.setAmount(entity.getAmount());
        loan.setTermMonths(entity.getTermMonths());
        loan.setStatus(entity.getStatus());
        loan.setRejectionReason(entity.getRejectionReason());
        loan.setRequestedAt(entity.getRequestedAt());
        loan.setReviewedAt(entity.getReviewedAt());
        if (entity.getReviewedBy() != null) {
            loan.setReviewedBy(userMapper.toDomain(entity.getReviewedBy()));
        }
        return loan;
    }
}
