package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSalarylineDisplay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrSalarylineDisplayRepo extends JpaRepository<HrSalarylineDisplay, Long>{
    
    @Modifying
     @Query(value = "UPDATE SA_COMPANY SET ID_CARD_SIGN_EMP  = :ID_CARD_SIGN_EMP ,"
             + "SETTLEMENT_BY  = :SETTLEMENT_BY ,LEAVE_APP_TO_EMP = :LEAVE_APP_TO_EMP,  BANK_STATEMENT_SIGNATORY  = :BANK_STATEMENT_SIGNATORY"
             + "SS_OG_NO  = :SS_OG_NO ,SS_CREATED_ON  = :SS_CREATED_ON"
              + "SS_MODIFIER   = :SS_MODIFIER,SS_COMPANY_NO   = :SS_COMPANY_NO"
             + " WHERE COMPANY_NO =:G_COMPANY_NO",nativeQuery = true)
     public void update(@Param("G_COMPANY_NO") Long companyNo,
             @Param("ID_CARD_SIGN_EMP") Long idCardSignEmp,
             @Param("SETTLEMENT_BY") Long settlementby,
             @Param("LEAVE_APP_TO_EMP") Long leaveAppToEmp,
             @Param("BANK_STATEMENT_SIGNATORY") Long bankSignatory,
             @Param("SS_OG_NO") Long ogNo ,
             @Param("SS_CREATED_ON") String createdOn,
              @Param("SS_MODIFIER") Long ssModifier,
               @Param("SS_COMPANY_NO") Long ssCompanyNo);


}