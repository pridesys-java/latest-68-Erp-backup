package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLoanAdvReqDocVerMem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrLoanAdvReqDocVerRepo extends JpaRepository<HrLoanAdvReqDocVerMem, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_LOANADVREQ_DOCVER_MEM WHERE LOANADVREQ_NO=:LOANADVREQ_NO", nativeQuery = true)
    public void deleteByReqNo(@Param("LOANADVREQ_NO") Long reqNo);
    
    @Modifying
    @Query(value = "select LOANADVREQ_DOCVER_MEM_NO from HR_LOANADVREQ_DOCVER_MEM ha where ha.LOANADVREQ_NO=:loanAdvReqNo", nativeQuery = true)
    List findAllMemNoByLoanAdvReqNo(Long loanAdvReqNo);

    @Modifying
    @Query(value = "delete from HR_LOANADVREQ_DOCVER_MEM ha where ha.LOANADVREQ_DOCVER_MEM_NO=:LOANADVREQ_DOCVER_MEM_NO", nativeQuery = true)
    void deleteByLoanAdvReqNo(Long LOANADVREQ_DOCVER_MEM_NO);

}
