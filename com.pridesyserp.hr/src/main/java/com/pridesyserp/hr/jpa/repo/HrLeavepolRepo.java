package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLeavepol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrLeavepolRepo extends JpaRepository<HrLeavepol, Long>{
    @Modifying
    @Query(value = "DELETE FROM HR_LEAVEPOL  WHERE LEAVE_NO=:LEAVE_NO", nativeQuery = true)
    public void delete(@Param("LEAVE_NO") Long leaveNo);
    
    @Modifying
    @Query(value = "DELETE FROM HR_LEAVEPOL  WHERE LEAVEPOL_NO=:LEAVEPOL_NO", nativeQuery = true)
    public void deleteHrLeavepol(@Param("LEAVEPOL_NO") Long leavepolNo);
    
//    @Modifying
//    @Query(value = "DELETE FROM HR_LEAVE_ADV_PRIORITYDTL  WHERE LEAVE_NO=:LEAVE_NO", nativeQuery = true)
//    public void deleteLeaveAdvPrirotyDtl(@Param("LEAVE_NO") Long leaveNo);
}