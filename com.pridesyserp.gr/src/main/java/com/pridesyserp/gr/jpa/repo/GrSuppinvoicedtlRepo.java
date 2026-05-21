package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrSuppinvoicedtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface GrSuppinvoicedtlRepo extends JpaRepository<GrSuppinvoicedtl, Long> {

    @Modifying
    @Query(value = "DELETE FROM GR_SUPPINVOICEDTL\n"
            + "          WHERE SUPPINVOICE_NO IN ( SELECT A.SUPPINVOICE_NO\n"
            + "            FROM GR_SUPPINVOICEDTL A, GR_SUPPINVOICE B\n"
            + "   WHERE A.SUPPINVOICE_NO = B.SUPPINVOICE_NO\n"
            + " AND B.SUPPDOC_NO IN (SELECT SUPPDOC_NO FROM GR_SUPPDOC WHERE SUPPDOC_NO=:SUPPDOC_NO))", nativeQuery = true)
    public void delete(@Param("SUPPDOC_NO") Long supDocNo);
    
      @Modifying
    @Query(value = "DELETE FROM GR_SUPPINVOICEDTL  WHERE SUPPINVOICE_NO=:SUPPINVOICE_NO", nativeQuery = true)
    public void deleteBySuppInvoiceNo(@Param("SUPPINVOICE_NO") Long suppInvoiceNo);
}
