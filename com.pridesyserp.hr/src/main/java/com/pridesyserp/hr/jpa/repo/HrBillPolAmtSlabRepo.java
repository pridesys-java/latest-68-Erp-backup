package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrBillPolAmtSlab;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrBillPolAmtSlabRepo extends JpaRepository<HrBillPolAmtSlab, Long>{ @Modifying
     @Query(value = "DELETE FROM HR_BILL_POL_AMT_SLAB  WHERE BILL_POL_NO=:BILL_POL_NO",nativeQuery = true)
     public void delete(@Param("BILL_POL_NO") Long billPolNo);


}