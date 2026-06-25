package com.makers.demo.controller;

import com.makers.demo.application.cqrs.command.ApproveLoanCommand;
import com.makers.demo.application.cqrs.command.CreateLoanCommand;
import com.makers.demo.application.cqrs.command.LoanCommandService;
import com.makers.demo.application.cqrs.command.RejectLoanCommand;
import com.makers.demo.application.dto.request.LoanRequestDTO;
import com.makers.demo.application.dto.request.RejectLoanRequestDTO;
import com.makers.demo.application.dto.response.LoanResponseDTO;
import com.makers.demo.infrastructure.security.UserDetailsImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/loans")
public class LoanCommandController {

    private final LoanCommandService commandService;

    public LoanCommandController(LoanCommandService commandService) {
        this.commandService = commandService;
    }

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<LoanResponseDTO> createLoan(
            @Valid @RequestBody LoanRequestDTO dto,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {

        CreateLoanCommand cmd = new CreateLoanCommand(userDetails.getId(), dto.amount(), dto.termMonths());
        return ResponseEntity.status(HttpStatus.CREATED).body(commandService.handle(cmd));
    }

    @PatchMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LoanResponseDTO> approveLoan(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {

        ApproveLoanCommand cmd = new ApproveLoanCommand(id, userDetails.getId());
        return ResponseEntity.ok(commandService.handle(cmd));
    }

    @PatchMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<LoanResponseDTO> rejectLoan(
            @PathVariable Long id,
            @Valid @RequestBody RejectLoanRequestDTO dto,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {

        RejectLoanCommand cmd = new RejectLoanCommand(id, userDetails.getId(), dto.rejectionReason());
        return ResponseEntity.ok(commandService.handle(cmd));
    }
}
