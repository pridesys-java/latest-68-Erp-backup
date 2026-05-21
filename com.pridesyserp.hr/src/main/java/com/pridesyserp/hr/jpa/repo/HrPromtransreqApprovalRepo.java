package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPromtransreqApproval;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface HrPromtransreqApprovalRepo extends JpaRepository<HrPromtransreqApproval, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_PROMTRANSREQ_APPROVAL WHERE PROMTRANSREQ_NO=:PROMTRANSREQ_NO", nativeQuery = true)
    public void deleteByReqNo(@Param("PROMTRANSREQ_NO") Long PROMTRANSREQ_NO);

    @Modifying
    @Query(value = "select APPROVAL_NO from HR_PROMTRANSREQ_APPROVAL ha where ha.PROMTRANSREQ_NO=:promTransReqNo", nativeQuery = true)
    List findAllApprovalNoByPromTransReqNo(Long promTransReqNo);

    @Modifying
    @Query(value = "delete from HR_PROMTRANSREQ_APPROVAL ha where ha.APPROVAL_NO=:approvalNo", nativeQuery = true)
    void deleteByApprovalNo(Long approvalNo);
}
