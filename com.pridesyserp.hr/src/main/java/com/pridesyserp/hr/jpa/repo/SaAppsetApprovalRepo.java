package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository(value = "saAppsetApproval")
public interface SaAppsetApprovalRepo extends JpaRepository<SaAppsetApproval, Long> {

    @Modifying
    @Query(value = "SELECT APPROVAL_NO FROM SA_APPSET_APPROVAL WHERE REF_PK_NO = :refPkNo", nativeQuery = true)
    List findAllByRefPkNo(Long refPkNo);

    @Modifying
    @Query(value = "DELETE FROM SA_APPSET_APPROVAL WHERE APPROVAL_NO = :id", nativeQuery = true)
    void deleteByApprovalNo(Long id);

}
