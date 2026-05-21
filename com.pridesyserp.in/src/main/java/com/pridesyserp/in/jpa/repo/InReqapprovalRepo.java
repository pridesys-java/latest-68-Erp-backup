package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InReqapproval;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InReqapprovalRepo extends JpaRepository<InReqapproval, Long> {

    @Modifying
    @Query(value = "DELETE FROM IN_REQAPPROVAL  WHERE REQ_NO=:REQ_NO", nativeQuery = true)
    public void deleteByReqNo(@Param("REQ_NO") Long reqNo);
    
    @Modifying
    @Query(value = "select APPROVAL_NO from IN_REQAPPROVAL ipra where ipra.REQ_NO = :reqNo", nativeQuery = true)
    List findAllApprovalNoByReqNo(Long reqNo);

    @Modifying
    @Query(value = "DELETE FROM IN_REQAPPROVAL WHERE APPROVAL_NO = :id", nativeQuery = true)
    void deleteByApprovalNo(Long id);
}
