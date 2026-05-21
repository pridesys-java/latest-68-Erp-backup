package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPensionPayrollDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrPensionPayrollDtlRepo extends JpaRepository<HrPensionPayrollDtl, Long>{@Modifying
     @Query(value = "DELETE FROM HR_PENSION_PAYROLL_DTL  WHERE PENSION_PAYROLL_NO = :PENSION_PAYROLL_NO  ",nativeQuery = true)
     public void delete(@Param("PENSION_PAYROLL_NO") Long pensionPayrollNO);
     
}