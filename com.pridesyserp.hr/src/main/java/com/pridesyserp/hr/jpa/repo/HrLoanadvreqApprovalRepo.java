
package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLoanadvreqApproval;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public interface HrLoanadvreqApprovalRepo extends JpaRepository<HrLoanadvreqApproval, Long>{

    @Modifying
    @Query(value = "select APPROVAL_NO from HR_NOC_APPROVAL where LOANADVREQ_NO = :id", nativeQuery = true)
    List findAllByAvdReqNo(Long id);

    @Modifying
    @Query(value = "DELETE FROM HR_LOANADVREQ_APPROVAL WHERE APPROVAL_NO = :id", nativeQuery = true)
    void deleteByApprovalNo(Long id);
}
