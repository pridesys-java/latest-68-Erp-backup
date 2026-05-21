package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InBillCharge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InBillChargeRepo extends JpaRepository<InBillCharge, Long>{
    
     @Modifying
    @Query(value = "DELETE FROM IN_BILL_CHARGE  WHERE BILL_NO=:BILL_NO", nativeQuery = true)
    public void delete(@Param("BILL_NO") Long billNo);
}
