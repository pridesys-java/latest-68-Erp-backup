package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEmpTermsCondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrEmpTermsConditionRepo extends JpaRepository<HrEmpTermsCondition, Long>{

    @Modifying
    @Query(value = "DELETE FROM HR_EMP_TERMS_CONDITION  WHERE EMP_NO=:EMP_NO", nativeQuery = true)
    public void delete(@Param("EMP_NO") Long empNo);
    
     @Modifying
    @Query(value = "DELETE FROM HR_EMP_TERMS_CONDITION  WHERE TERMS_CONDATION_NO=:TERMS_CONDATION_NO", nativeQuery = true)
    public void deleteTermCondition(@Param("TERMS_CONDATION_NO") Long termCondition);

}
