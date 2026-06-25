package com.makers.demo.controller;

import com.makers.demo.application.cqrs.query.GetLoanByIdQuery;
import com.makers.demo.application.cqrs.query.GetLoansByUserQuery;
import com.makers.demo.application.cqrs.query.LoanQueryService;
import com.makers.demo.application.dto.response.LoanResponseDTO;
import com.makers.demo.infrastructure.security.UserDetailsImpl;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/loans")
public class LoanQueryController {

    private final LoanQueryService queryService;

    public LoanQueryController(LoanQueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping("/my")
    public List<LoanResponseDTO> getMyLoans(
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return queryService.handle(new GetLoansByUserQuery(userDetails.getId()))
                .collectList()
                .block();
    }

    @GetMapping
    public List<LoanResponseDTO> getAllLoans() {
        return queryService.findAll()
                .collectList()
                .block();
    }

    @GetMapping("/{id}")
    public LoanResponseDTO getLoanById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return queryService.handle(new GetLoanByIdQuery(id, userDetails.getId(), userDetails.getRole()))
                .block();
    }
}
