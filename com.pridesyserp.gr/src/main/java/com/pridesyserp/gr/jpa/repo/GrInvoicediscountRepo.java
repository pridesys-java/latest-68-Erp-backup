package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrInvoicediscount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface GrInvoicediscountRepo extends JpaRepository<GrInvoicediscount, Long>{
    @Modifying
    @Query(value = "DELETE FROM GR_INVOICEDISCOUNT  WHERE INVOICE_NO=:INVOICE_NO", nativeQuery = true)
    public void delete(@Param("INVOICE_NO") Long invoiceNo);
}