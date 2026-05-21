package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrSuppinvoicemrr;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GrSuppinvoicemrrRepo extends JpaRepository<GrSuppinvoicemrr, Long> {

    @Modifying
    @Query(value = "        DELETE FROM GR_SUPPINVOICEMRR \n"
            + "WHERE SUPPINVOICEDTL_NO IN ( SELECT B.SUPPINVOICEDTL_NO\n"
            + "FROM GR_SUPPINVOICEDTL B\n"
            + "WHERE B.SUPPINVOICEDTL_NO IN (SELECT SUPPINVOICEDTL_NO FROM GR_SUPPINVOICEDTL WHERE SUPPINVOICE_NO IN (SELECT SUPPINVOICE_NO \n"
            + "FROM GR_SUPPINVOICE \n"
            + "WHERE SUPPDOC_NO IN (SELECT SUPPDOC_NO FROM GR_SUPPDOC WHERE SUPPDOC_NO=:SUPPDOC_NO))))", nativeQuery = true)
    public void delete(@Param("SUPPDOC_NO") Long supDocNO);
    
    @Modifying
    @Query(value = "        DELETE FROM GR_SUPPINVOICEMRR \n"
            + "WHERE SUPPINVOICEDTL_NO IN ( SELECT B.SUPPINVOICEDTL_NO\n"
            + "FROM GR_SUPPINVOICEDTL B\n"
            + "WHERE B.SUPPINVOICEDTL_NO IN (SELECT SUPPINVOICEDTL_NO FROM GR_SUPPINVOICEDTL WHERE SUPPINVOICE_NO IN (SELECT SUPPINVOICE_NO \n"
            + "FROM GR_SUPPINVOICE \n"
            + "WHERE SUPPINVOICE_NO =:SUPPINVOICE_NO)))", nativeQuery = true)
    public void deleteBySuppInvoiceNo(@Param("SUPPINVOICE_NO") Long supInvoiceNo);
    
    
    @Modifying
    @Query(value = "DELETE FROM GR_SUPPINVOICEMRR  WHERE SUPPINVOICEDTL_NO=:SUPPINVOICEDTL_NO", nativeQuery = true)
    public void deleteBySuppInvoiceDtlNo(@Param("SUPPINVOICEDTL_NO") Long suppInvoiceDtlNo);
}


