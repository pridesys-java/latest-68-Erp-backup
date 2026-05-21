package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPurreqsupplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InPurreqsupplierRepo extends JpaRepository<InPurreqsupplier, Long> {

    @Modifying
    @Query(value = "DELETE FROM IN_PURREQSUPPLIER  WHERE PREQ_NO=:PREQ_NO", nativeQuery = true)
    public void delete(@Param("PREQ_NO") Long pReqNo);
}
