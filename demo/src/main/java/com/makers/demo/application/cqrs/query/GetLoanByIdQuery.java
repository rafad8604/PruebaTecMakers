package com.makers.demo.application.cqrs.query;

import com.makers.demo.domain.enums.UserRole;

public record GetLoanByIdQuery(Long loanId, Long currentUserId, UserRole currentRole) {}
