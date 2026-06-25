package com.makers.demo;

import com.makers.demo.application.dto.request.LoanRequestDTO;
import com.makers.demo.application.dto.response.LoanResponseDTO;
import com.makers.demo.application.usecase.loan.ApproveLoanUseCase;
import com.makers.demo.application.usecase.loan.RejectLoanUseCase;
import com.makers.demo.application.usecase.loan.RequestLoanUseCase;
import com.makers.demo.exception.BusinessException;
import com.makers.demo.infrastructure.persistence.jpa.UserJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@Transactional
class LoanUseCaseIntegrationTest {

    @Autowired RequestLoanUseCase requestLoanUseCase;
    @Autowired ApproveLoanUseCase approveLoanUseCase;
    @Autowired RejectLoanUseCase rejectLoanUseCase;
    @Autowired UserJpaRepository userJpaRepository;

    private Long userId;
    private Long adminId;

    @BeforeEach
    void setUp() {
        userId  = userJpaRepository.findByEmail("usuario@test.com").orElseThrow().getId();
        adminId = userJpaRepository.findByEmail("admin@test.com").orElseThrow().getId();
    }

    @Test
    void solicitarPrestamo_conDatosValidos_debeCrearPrestamoPendiente() {
        LoanRequestDTO dto = new LoanRequestDTO(new BigDecimal("5000.00"), 12);

        LoanResponseDTO result = requestLoanUseCase.execute(userId, dto);

        assertNotNull(result.id());
        assertEquals("PENDIENTE", result.status());
        assertEquals(0, new BigDecimal("5000.00").compareTo(result.amount()));
        assertEquals(12, result.termMonths());
        assertNotNull(result.requestedAt());
    }

    @Test
    void aprobarPrestamo_conEstadoPendiente_debeRetornarAprobado() {
        LoanResponseDTO loan = requestLoanUseCase.execute(
                userId, new LoanRequestDTO(new BigDecimal("3000.00"), 6));

        LoanResponseDTO result = approveLoanUseCase.execute(loan.id(), adminId);

        assertEquals("APROBADO", result.status());
        assertNotNull(result.reviewedAt());
    }

    @Test
    void rechazarPrestamo_conIdInexistente_debeLanzarExcepcion() {
        BusinessException ex = assertThrows(BusinessException.class,
                () -> rejectLoanUseCase.execute(999L, adminId, "ID inexistente"));

        assertEquals("Préstamo no encontrado", ex.getMessage());
        assertEquals(HttpStatus.NOT_FOUND, ex.getStatus());
    }
}
