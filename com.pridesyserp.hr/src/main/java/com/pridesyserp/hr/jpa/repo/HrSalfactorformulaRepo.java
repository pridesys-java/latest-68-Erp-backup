package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSalfactorformula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrSalfactorformulaRepo extends JpaRepository<HrSalfactorformula, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_SALFACTORFORMULA  WHERE SALEFFECTTYPESETUP_NO=:SALEFFECTTYPESETUP_NO", nativeQuery = true)
    public void delete(@Param("SALEFFECTTYPESETUP_NO") Long setuPno);
    
     @Modifying
    @Query(value = "DELETE FROM HR_SALFACTORFORMULA  WHERE SALFACTORFORMULA_NO=:SALFACTORFORMULA_NO", nativeQuery = true)
    public void deleteByPk(@Param("SALFACTORFORMULA_NO") Long setuPno);

}
