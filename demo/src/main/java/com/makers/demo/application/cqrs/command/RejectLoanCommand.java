package com.makers.demo.application.cqrs.command;

public record RejectLoanCommand(Long loanId, Long adminId, String reason) {}
