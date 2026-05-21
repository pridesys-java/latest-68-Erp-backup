package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlAdjInvoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlAdjInvoiceRepo extends JpaRepository<SlAdjInvoice, Long>{
    @Modifying
    @Query(value = " DELETE FROM SL_ADJ_INVOICE\n"
            + "          WHERE SI_DTL_NO IN ( SELECT A.SI_DTL_NO\n"
            + "           FROM SL_ADJ_INVOICE A, SL_PIDTL B\n"
            + "          WHERE A.SI_DTL_NO = B.SI_DTL_NO\n"
            + "        AND B.PI_NO IN (SELECT PI_NO FROM SL_PI WHERE PI_NO=:PI_NO))", nativeQuery = true)
    public void delete(@Param("PI_NO") Long piNo);
    
     @Modifying
    @Query(value = "DELETE FROM SL_PIDTL  WHERE PIDTL_NO=:PIDTL_NO", nativeQuery = true)
    public void deleteDtl(@Param("PIDTL_NO") Long piDtlNo);
}

