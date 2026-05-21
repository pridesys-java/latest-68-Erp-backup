package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InPurreqdtlRepo extends JpaRepository<InPurreqdtl, Long>{ 
    @Modifying
    @Query(value = "UPDATE IN_PURREQDTL\n" +
"   SET PREQ_QTY = NVL (PREQ_QTY, 0) + NVL (NVL (:APPROVED_QTY, :REQ_QTY), 0), \n" +
"       APPROVED_QTY =\n" +
"          NVL (APPROVED_QTY, 0) + NVL (NVL (:APPROVED_QTY, :REQ_QTY), 0), \n" +
"       UNIT_PRICE_APROX =\n" +
"            (  DECODE (NVL (:UNIT_PRICE_APROX, 0),\n" +
"                       0, NVL (:APPROX_VALUE, 0),\n" +
"                       UNIT_PRICE_APROX)\n" +
"             + DECODE (NVL (:APPROX_VALUE, 0),\n" +
"                       0, NVL (UNIT_PRICE_APROX, 0),\n" +
"                       :APPROX_VALUE))\n" +
"          / 2                                                      \n" +
" WHERE PREQDTL_NO = :PREQDTL_NO;", nativeQuery = true)
    public void updateDtl(@Param("PREQDTL_NO") Long reqDtlNo,@Param("APPROVED_QTY") Double approveQty
    ,@Param("REQ_QTY") Double reqQty,@Param("UNIT_PRICE_APROX") Double unitPriceApprox
    ,@Param("APPROX_VALUE") Double approveValue);
    
    
    
    @Modifying
    @Query(value = "DELETE FROM IN_PURREQDTL  WHERE PREQ_NO=:PREQ_NO", nativeQuery = true)
    public void delete(@Param("PREQ_NO") Long pReqNo);
    
    @Query(value = " select f_sequence('S_IN_PURREQDTL') from dual ", nativeQuery = true)
	public Long getDtlPkNo();

}