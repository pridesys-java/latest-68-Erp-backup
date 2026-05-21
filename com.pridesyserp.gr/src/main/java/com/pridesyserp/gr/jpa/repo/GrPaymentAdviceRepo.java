package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrPaymentAdvice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrPaymentAdviceRepo extends JpaRepository<GrPaymentAdvice, Long> {

}