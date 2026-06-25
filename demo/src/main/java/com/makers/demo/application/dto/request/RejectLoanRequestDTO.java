package com.makers.demo.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RejectLoanRequestDTO(

        @NotBlank(message = "El motivo de rechazo es obligatorio")
        String rejectionReason
) {}
