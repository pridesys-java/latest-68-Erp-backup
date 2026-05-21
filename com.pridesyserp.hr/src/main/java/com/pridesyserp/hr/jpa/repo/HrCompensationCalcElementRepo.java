package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrCompensationCalcElement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrCompensationCalcElementRepo extends JpaRepository<HrCompensationCalcElement, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_COMPENSATION_CALC_ELEMENT  WHERE COMPRULE_NO=:COMPRULE_NO", nativeQuery = true)
    public void delete(@Param("COMPRULE_NO") Long compRuleNo);
}
//LEAVEPAYROLL_NO