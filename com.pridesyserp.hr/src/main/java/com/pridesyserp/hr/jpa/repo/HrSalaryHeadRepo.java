package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSalaryHead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrSalaryHeadRepo extends JpaRepository<HrSalaryHead, Long>{  @Modifying
    @Query(value = "DELETE FROM HR_SALARY_HEAD  WHERE PROCESS_NO=:PROCESS_NO", nativeQuery = true)
    public void delete(@Param("PROCESS_NO") Long processNo);
}