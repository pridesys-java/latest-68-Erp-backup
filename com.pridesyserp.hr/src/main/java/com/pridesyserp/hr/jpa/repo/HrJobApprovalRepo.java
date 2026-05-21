package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrJobReqApproval;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface HrJobApprovalRepo extends JpaRepository<HrJobReqApproval, Long> {

    @Modifying
    @Query(value = "SELECT APPROVAL_NO FROM HR_REQ_APPROVAL WHERE REQ_NO = :reqNo", nativeQuery = true)
    List findAllByReqNo(Long reqNo);

    @Modifying
    @Query(value = "DELETE FROM HR_REQ_APPROVAL WHERE APPROVAL_NO = :id", nativeQuery = true)
    void deleteByApprovalNo(Long id);

//    @Modifying
//    @Query(value = "SELECT APPROVAL_NO FROM HR_PRL_APPROVAL WHERE PRL_APP_NO = :PRL_APP_NO AND APP_PROCESSTYPE_NO = :APP_PROCESSTYPE_NO", nativeQuery = true)
//    public List findAllByAppNoAndAppProcessTypeNo(Long PRL_APP_NO, Long APP_PROCESSTYPE_NO);
}
