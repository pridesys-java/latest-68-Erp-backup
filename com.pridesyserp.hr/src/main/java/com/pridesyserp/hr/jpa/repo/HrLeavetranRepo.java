package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrLeavetranRepo extends JpaRepository<HrLeavetran, Long>{ 
    @Modifying
     @Query(value = "UPDATE   HR_LEAVETRAN SET  DESCR =:DESCR  WHERE LEAVETRAN_NO = :LEAVETRAN_NO",nativeQuery = true)
     public void update(@Param("DESCR") String descr,@Param("LEAVETRAN_NO") Long leaveTrnNo);
     
     @Modifying
     @Query(value = "DELETE FROM HR_LEAVETRAN_APPROVAL WHERE LEAVETRAN_NO = :LEAVETRAN_NO",nativeQuery = true) 
     public void deleteApproval(@Param("LEAVETRAN_NO") Long leaveTrnNo);
     
     
     @Query(value = "SELECT DISTINCT SD.NEXT_STATUS_NO "
             + " FROM SA_APPSET S, SA_APPSETDTL SD "
             + " WHERE S.APPSET_NO = SD.APPSET_NO "
             + "    AND S.APP_PROCESSTYPE_NO = 5032000004 "
             + "    AND S.BU_NO = (SELECT E.BU_NO FROM HR_EMP E WHERE E.EMP_NO = :EMP_NO) "
             + "    AND SD.STATUS_NO = 0"
           ,nativeQuery = true) 
     public Double appProcessTypeNo(@Param("EMP_NO") Long empNo);
     
    


}