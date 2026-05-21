package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrConfigRepo extends JpaRepository<HrConfig, Long>{
     @Modifying
     @Query(value = "UPDATE HR_CONFIG SET HR_WEEK_START_DAY = :HR_WEEK_START_DAY,"
             + "HR_WEEKEND1 = :HR_WEEKEND1,HR_WEEKEND2 = :HR_WEEKEND2,  HR_OFFICE_HOUR = :HR_OFFICE_HOUR,"
           + "SS_MODIFIER = :SS_MODIFIER,SS_MODIFIED_ON = :SS_MODIFIED_ON"
          //   + "SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),SS_MODIFIER = :SS_MODIFIER"
             + " WHERE HR_CONFIG_NO=:HR_CONFIG_NO",nativeQuery = true)
     public void update(@Param("HR_CONFIG_NO") Long configNo,
             @Param("HR_WEEK_START_DAY") Long weekStartDay,
             @Param("HR_WEEKEND1") Long weekEnd1,
             @Param("HR_WEEKEND2") Long weekEnd2,
             @Param("HR_OFFICE_HOUR") Long officeHour,
             @Param("SS_MODIFIER") Long user ,
             @Param("SS_MODIFIED_ON") String pDate);
     
     @Modifying
    @Query(value = "UPDATE  HR_CONFIG SET HR_LEAVE_HOUR =:HR_LEAVE_HOUR ,SS_MODIFIER =:SS_MODIFIER ,"
            + "SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS') WHERE ROWNUM =1", nativeQuery = true)
    public void updateConfig(@Param("HR_LEAVE_HOUR") Double leaveHour,@Param("SS_MODIFIER") Long empNo);


}