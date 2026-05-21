package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrSuppinvoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface GrSuppinvoiceRepo extends JpaRepository<GrSuppinvoice, Long> {

    @Modifying
    @Query(value = "DELETE FROM GR_SUPPINVOICE  WHERE SUPPDOC_NO=:SUPPDOC_NO", nativeQuery = true)
    public void delete(@Param("SUPPDOC_NO") Long supDocNo);
}
