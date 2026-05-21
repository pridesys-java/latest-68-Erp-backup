package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.SlPaymentDiscount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrSlPaymentDiscountRepo extends JpaRepository<SlPaymentDiscount, Long> {

}