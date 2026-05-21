
package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLoanadvoffApproval;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public interface HrLoanadvoffApprovalRepo extends JpaRepository<HrLoanadvoffApproval, Long>{
    
    @Modifying
    @Query(value = "DELETE FROM HR_LOANADVOFF_APPROVAL WHERE LOANADVOFF_ORDER_NO=:LOANADVOFF_ORDER_NO", nativeQuery = true)
    public void deleteByReqNo(@Param("LOANADVOFF_ORDER_NO") Long LOANADVOFF_ORDER_NO);
    
    @Modifying
    @Query(value = "select APPROVAL_NO from HR_LOANADVOFF_APPROVAL h where h.LOANADVOFF_ORDER_NO=:offOrderNo", nativeQuery = true)
    List findAllApprovalNoByLoanAdvOffOrderNo(Long offOrderNo);

    @Modifying
    @Query(value = "delete from HR_LOANADVOFF_APPROVAL h where h.APPROVAL_NO=:APPROVAL_NO", nativeQuery = true)
    void deleteByApprovalNo(Long APPROVAL_NO);
}
