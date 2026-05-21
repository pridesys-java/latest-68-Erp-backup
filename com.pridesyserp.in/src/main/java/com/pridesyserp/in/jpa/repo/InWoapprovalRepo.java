package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InWoapproval;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
public interface InWoapprovalRepo extends JpaRepository<InWoapproval, Long>{


    @Modifying
    @Query(value = "select APPROVAL_NO from IN_WOAPPROVAL iwa where iwa.WO_NO = :workOrderNo", nativeQuery = true)
    List findAllApprovalNoByWoNo(Long workOrderNo);


    @Modifying
    @Query(value = "DELETE FROM IN_WOAPPROVAL WHERE APPROVAL_NO = :id", nativeQuery = true)
    void deleteByApprovalNo(Long id);

    @Modifying
    @Query(value = "DELETE FROM IN_WOAPPROVAL WHERE WO_NO = :WO_NO", nativeQuery = true)
    void deleteByWoNo(Long WO_NO);
}