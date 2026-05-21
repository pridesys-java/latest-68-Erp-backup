package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.SlPaymentDiscountMlc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrSlPaymentDiscountMlcRepo extends JpaRepository<SlPaymentDiscountMlc, Long> {

}