package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrAppDualCharge;
import com.pridesyserp.hr.jpa.entity.HrAppeduqual;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrAppDualChargeRepo extends JpaRepository<HrAppDualCharge, Long>{

@Modifying
     @Query(value = "DELETE FROM HR_EMP_DUAL_CHARGE  WHERE EMP_DUAL_CHARGE_NO=:EMP_DUAL_CHARGE_NO",nativeQuery = true)
     public void delete(@Param("EMP_DUAL_CHARGE_NO") Long EMP_DUAL_CHARGE_NO);


}