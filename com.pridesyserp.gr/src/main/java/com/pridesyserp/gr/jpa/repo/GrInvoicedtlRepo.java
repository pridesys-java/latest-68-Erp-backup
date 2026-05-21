package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrInvoicedtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface GrInvoicedtlRepo extends JpaRepository<GrInvoicedtl, Long>{
 @Modifying
    @Query(value = " DELETE FROM GR_INVOICESIZEDTL\n" +
"            WHERE INVOICEDTL_NO IN ( SELECT A.INVOICEDTL_NO\n" +
"             FROM GR_INVOICESIZEDTL A, GR_INVOICEDTL B\n" +
"            WHERE A.INVOICEDTL_NO = B.INVOICEDTL_NO\n" +
"           AND B.INVOICE_NO IN (SELECT INVOICE_NO FROM GR_INVOICE WHERE INVOICE_NO=:INVOICE_NO))", nativeQuery = true)
    public void delete(@Param("INVOICE_NO") Long invoiceNo);
}
