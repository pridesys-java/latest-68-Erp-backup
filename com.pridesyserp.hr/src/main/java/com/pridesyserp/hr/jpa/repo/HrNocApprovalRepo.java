package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrNocApproval;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface HrNocApprovalRepo extends JpaRepository<HrNocApproval, Long> {

    @Modifying
    @Query(value = "select APPROVAL_NO from HR_NOC_APPROVAL where NOC_NO = :nocNo", nativeQuery = true)
    List findAllByNocNo(Long nocNo);

    @Modifying
    @Query(value = "DELETE FROM HR_NOC_APPROVAL WHERE APPROVAL_NO = :id", nativeQuery = true)
    void deleteByApprovalNo(Long id);
}
