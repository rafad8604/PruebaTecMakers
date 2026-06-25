package com.makers.demo.infrastructure.persistence.jpa;

import com.makers.demo.infrastructure.persistence.entity.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LoanJpaRepository extends JpaRepository<LoanEntity, Long> {

    @Query("SELECT l FROM LoanEntity l WHERE l.user.id = :userId")
    List<LoanEntity> findByUserId(@Param("userId") Long userId);
}
