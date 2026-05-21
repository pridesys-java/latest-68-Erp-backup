package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrOtreq;
import java.sql.Date;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrOtreqRepo extends JpaRepository<HrOtreq, Long>{
 @Modifying
    @Query(value = "INSERT INTO HR_OTEMP (OTEMP_NO,\n" +
"                               EMP_NO,\n" +
"                               REQDTL_NO,\n" +
"                               COMPANY_NO,\n" +
"                               SS_CREATOR,\n" +
"                               SS_CREATED_ON)\n" +
"              VALUES (:OTEMP_NO,\n" +
"                      :EMP_NO,\n" +
"                      :REQDTL_NO,\n" +
"                      :G_COMPANY_NO,\n" +
"                      :G_USER_NO,\n" +
"                      :V_CR_DT)", nativeQuery = true)
    public void insertOtEmp(@Param("OTEMP_NO") Long schdpolNo,
            @Param("EMP_NO") Long empNo,
            @Param("REQDTL_NO") Long reqDtlNo,
             @Param("G_COMPANY_NO") Long companyNo,
               @Param("G_USER_NO") Long userNo,
                 @Param("V_CR_DT") String pDate);
    
}