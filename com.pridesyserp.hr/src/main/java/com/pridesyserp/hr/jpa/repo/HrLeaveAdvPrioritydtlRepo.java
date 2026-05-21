package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLeaveAdvPrioritydtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrLeaveAdvPrioritydtlRepo extends JpaRepository<HrLeaveAdvPrioritydtl, Long>{
@Modifying
    @Query(value = "DELETE FROM HR_LEAVE_ADV_PRIORITYDTL  WHERE LEAVE_ADV_NO=:LEAVE_ADV_NO", nativeQuery = true)
    public void delete(@Param("LEAVE_ADV_NO") Long LEAVE_ADV_NO);
}