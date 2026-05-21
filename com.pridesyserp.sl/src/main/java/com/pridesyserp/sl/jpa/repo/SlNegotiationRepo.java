package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlNegotiation;
import java.sql.Date;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlNegotiationRepo extends JpaRepository<SlNegotiation, Long>{@Modifying
     @Query(value = "UPDATE SL_DOC  SET FINALLY_SETTLED_FLAG = 1, \n" +
"        PAYMENT_RCVD_DATE = :REALIZATION_DATE \n" +
"        WHERE SL_CONTRACT_NO = :SALESCONTRACT_NO  \n" +
"        AND BANK_REF_NO  = :BANK_REF_NO",nativeQuery = true)
     public void update(@Param("REALIZATION_DATE") Date realizationDate,@Param("SALESCONTRACT_NO") Long salesContactNo,
             @Param("BANK_REF_NO") String bankRefNo);
}