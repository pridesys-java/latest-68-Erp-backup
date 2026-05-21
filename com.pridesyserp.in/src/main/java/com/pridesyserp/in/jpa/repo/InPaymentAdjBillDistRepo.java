package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPaymentAdjBillDist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface InPaymentAdjBillDistRepo extends JpaRepository<InPaymentAdjBillDist, Long>{
    
     @Modifying
    @Query(value = "DELETE FROM IN_PAYMENT_ADJ_BILL_DIST  WHERE BILL_NO=:BILL_NO", nativeQuery = true)
    public void delete(@Param("BILL_NO") Long billNo);
}

