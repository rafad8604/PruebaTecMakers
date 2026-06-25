package com.makers.demo.application.cqrs.query;

import com.makers.demo.application.dto.response.LoanResponseDTO;
import com.makers.demo.application.usecase.loan.GetAllLoansUseCase;
import com.makers.demo.application.usecase.loan.GetLoanByIdUseCase;
import com.makers.demo.application.usecase.loan.GetMyLoansUseCase;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;


@Service
public class LoanQueryService {

    private final GetMyLoansUseCase getMyLoansUseCase;
    private final GetAllLoansUseCase getAllLoansUseCase;
    private final GetLoanByIdUseCase getLoanByIdUseCase;

    public LoanQueryService(GetMyLoansUseCase getMyLoansUseCase,
                            GetAllLoansUseCase getAllLoansUseCase,
                            GetLoanByIdUseCase getLoanByIdUseCase) {
        this.getMyLoansUseCase = getMyLoansUseCase;
        this.getAllLoansUseCase = getAllLoansUseCase;
        this.getLoanByIdUseCase = getLoanByIdUseCase;
    }

    public Flux<LoanResponseDTO> handle(GetLoansByUserQuery query) {
        return Mono.fromCallable(() -> getMyLoansUseCase.execute(query.userId()))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable);
    }

    public Flux<LoanResponseDTO> findAll() {
        return Mono.fromCallable(getAllLoansUseCase::execute)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable);
    }

    public Mono<LoanResponseDTO> handle(GetLoanByIdQuery query) {
        return Mono.fromCallable(() ->
                        getLoanByIdUseCase.execute(query.loanId(), query.currentUserId(), query.currentRole()))
                .subscribeOn(Schedulers.boundedElastic());
    }
}
