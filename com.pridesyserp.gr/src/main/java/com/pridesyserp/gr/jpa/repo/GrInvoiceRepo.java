package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrInvoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface GrInvoiceRepo extends JpaRepository<GrInvoice, Long>{ 

    @Modifying
    @Query(value = "UPDATE GR_INVOICE\n"
            + "   SET POST_BY = G_USER_NO, POST_FLAG = 1, POST_DATE = SYSDATE\n"
            + " WHERE INVOICE_NO = :INVOICE_NO", nativeQuery = true)
    public void updateInvoiceChecked(@Param("INVOICE_NO") Long importNo);

    @Modifying
    @Query(value = "UPDATE GR_INVOICE\n"
            + "SET POST_BY=null,\n"
            + "POST_FLAG=null,\n"
            + "POST_DATE=null        \n"
            + "WHERE INVOICE_NO=:INVOICE_NO", nativeQuery = true)
    public void updateInvoiceUnchecked(@Param("INVOICE_NO") Long importNo);
}
