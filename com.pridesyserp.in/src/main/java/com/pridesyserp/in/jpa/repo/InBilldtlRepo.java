package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InBilldtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InBilldtlRepo extends JpaRepository<InBilldtl, Long> {

    @Modifying
    @Query(value = "DELETE FROM IN_BILLDTL  WHERE BILL_NO=:BILL_NO", nativeQuery = true)
    public void delete(@Param("BILL_NO") Long billNo);
}
