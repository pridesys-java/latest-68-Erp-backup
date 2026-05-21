package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrBanksalaryExc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrBanksalaryExcRepo extends JpaRepository<HrBanksalaryExc, Long>{
     @Modifying
    @Query(value = "DELETE FROM HR_BANKSALARY_EXC  WHERE BANKSALARY_EXC_MST_NO=:BANKSALARY_EXC_MST_NO", nativeQuery = true)
    public void delete(@Param("BANKSALARY_EXC_MST_NO") Long bankSalaryMstNo);
}