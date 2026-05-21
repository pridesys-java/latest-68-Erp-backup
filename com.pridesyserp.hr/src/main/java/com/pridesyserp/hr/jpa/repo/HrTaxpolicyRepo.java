package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrTaxpolicy;
import java.sql.Date;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrTaxpolicyRepo extends JpaRepository<HrTaxpolicy, Long>{
    @Modifying
    @Query(value = "UPDATE SA_WITHHOLDTAX\n" +
"   SET POL_NAME = :POL_NAME,\n" +
"       DESCR = :DESCR,\n" +
"       ELEMENT_NO = :ELEMENT_NO,\n" +
"       EFF_DATE = :EFF_DATE,\n" +
"       MIN_TAX_AMT = :MIN_TAX_AMT,\n" +
"       HR = :HR,\n" +
"       PR = :PR,\n" +
"       INV = :INV,\n" +
"       PD = :PD,\n" +
"       OO = :OO,\n" +
"       SL = :SL,\n" +
"       GENDER = :GENDER,\n" +
"       FA = :FA,\n" +
"       COMPANY_NO = :COMPANY_NO\n" +
" WHERE POL_NO = :POL_NO", nativeQuery = true)
    public void update(@Param("POL_NO") Long polNo,
            @Param("POL_NAME") String polName,
            @Param("DESCR") String descr,
            @Param("ELEMENT_NO") Long elementNo,
            @Param("EFF_DATE") Date eefDate,
            @Param("MIN_TAX_AMT") Long minTaxAmt,
            @Param("HR") Long hr,
            @Param("PR") Long pr,
            @Param("INV") Long inv,
            @Param("PD") Long pd,
            @Param("FA") Long fa,
            @Param("OO") Long oo,
            @Param("SL") Long sl,
            @Param("GENDER") String gender,
            @Param("COMPANY_NO") Long companyNo);
    
    @Modifying
     @Query(value = "DELETE FROM HR_TAXPOLICY  WHERE POL_NO=:POL_NO",nativeQuery = true)
     public void delete(@Param("POL_NO") Long polNo);

}


