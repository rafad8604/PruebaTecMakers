package com.makers.demo.application.cqrs.command;

import java.math.BigDecimal;

public record CreateLoanCommand(Long userId, BigDecimal amount, Integer termMonths) {}
