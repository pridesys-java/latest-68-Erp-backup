package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrAdvReqApproval;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrAdvReqApprovalRepo extends JpaRepository<HrAdvReqApproval, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_LOANADVREQ_APPROVAL WHERE LOANADVREQ_COM_NO=:LOANADVREQ_COM_NO", nativeQuery = true)
    public void deleteByReqNo(@Param("LOANADVREQ_COM_NO") Long LOANADVREQ_COM_NO);
    
    @Modifying
    @Query(value = "select APPROVAL_NO from HR_LOANADVREQ_APPROVAL ha where ha.LOANADVREQ_COM_NO=:loanAdvReqComNo", nativeQuery = true)
    List findAllApprovalNoByLoanAdvReqComNo(Long loanAdvReqComNo);




    @Modifying
    @Query(value = "delete from HR_LOANADVREQ_APPROVAL ha where ha.APPROVAL_NO=:loanAdvReqComNo", nativeQuery = true)
    void deleteByApprovalNo(Long loanAdvReqComNo);
}
