package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLoanadvreq;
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
public interface HrLoanadvreqRepo extends JpaRepository<HrLoanadvreq, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_LOANADVREQ WHERE LOANADVREQ_NO=:LOANADVREQ_NO", nativeQuery = true)
    public void deleteLoanAdvReq(@Param("LOANADVREQ_NO") Long LOANADVREQ_NO);

    @Modifying
    @Query(value = "SELECT LOANADVREQ_NO FROM HR_LOANADVREQ WHERE LOANADVREQ_COM_NO = :id", nativeQuery = true)
    public List findAllByReqComNo(Long id);

}
