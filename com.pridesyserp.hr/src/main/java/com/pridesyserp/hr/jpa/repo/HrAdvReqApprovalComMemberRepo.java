package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrAdvReqApprovalMember;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrAdvReqApprovalComMemberRepo extends JpaRepository<HrAdvReqApprovalMember, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_LOANADVREQ_COM_MEMBER  WHERE LOANADVREQ_COMMITE_MEMBER_NO=:LOANADVREQ_COMMITE_MEMBER_NO", nativeQuery = true)
    public void deleteLoanAdvComMember(@Param("LOANADVREQ_COMMITE_MEMBER_NO") Long LOANADVREQ_COMMITE_MEMBER_NO);

//    @Modifying
//    @Query(value = "DELETE FROM HR_LOANADVREQ_APPROVAL WHERE LOANADVREQ_COM_NO=:LOANADVREQ_COM_NO", nativeQuery = true)
//    public void deleteByReqNo(@Param("LOANADVREQ_COM_NO") Long reqNo);
//    
//    @Modifying
//    @Query(value = "select APPROVAL_NO from HR_LOANADVREQ_APPROVAL ha where ha.LOANADVREQ_COM_NO=:loanAdvReqComNo", nativeQuery = true)
//    List findAllApprovalNoByLoanAdvReqComNo(Long loanAdvReqComNo);
//
//
//
//
//    @Modifying
//    @Query(value = "delete from HR_LOANADVREQ_APPROVAL ha where ha.APPROVAL_NO=:loanAdvReqComNo", nativeQuery = true)
//    void deleteByApprovalNo(Long loanAdvReqComNo);
    
    @Modifying
    @Query(value = "SELECT LOANADVREQ_COMMITE_MEMBER_NO FROM HR_LOANADVREQ_COM_MEMBER WHERE LOANADVREQ_COM_NO = :id", nativeQuery = true)
    List findAllByComNo(Long id);

    @Modifying
    @Query(value = "DELETE FROM HR_LOANADVREQ_COM_MEMBER WHERE LOANADVREQ_COMMITE_MEMBER_NO = :id", nativeQuery = true)
    void deleteAllByComNo(Long id);
}
