package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLeavepayrolldtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrLeavepayrolldtlRepo extends JpaRepository<HrLeavepayrolldtl, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_LEAVEPAYROLLDTL  WHERE LEAVEPAYROLL_NO=:LEAVEPAYROLL_NO", nativeQuery = true)
    public void delete(@Param("LEAVEPAYROLL_NO") Long leavePayrollNo);
}
