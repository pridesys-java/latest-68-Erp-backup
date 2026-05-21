package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InBillPaymentdist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InBillPaymentdistRepo extends JpaRepository<InBillPaymentdist, Long>{ 
    @Modifying
    @Query(value = "DELETE FROM IN_BILL_PAYMENTDIST  WHERE BILL_PAYNO=:BILL_PAYNO", nativeQuery = true)
    public void delete(@Param("BILL_PAYNO") Long bilPayNo);
}
