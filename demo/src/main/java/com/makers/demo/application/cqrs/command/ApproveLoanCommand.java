package com.makers.demo.application.cqrs.command;

public record ApproveLoanCommand(Long loanId, Long adminId) {}
