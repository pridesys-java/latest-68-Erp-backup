package com.pridesyserp.hr.jpa.repo;


import com.pridesyserp.hr.jpa.entity.HrFsBillPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrFsBillPaymentRepo extends JpaRepository<HrFsBillPayment, Long> {

}