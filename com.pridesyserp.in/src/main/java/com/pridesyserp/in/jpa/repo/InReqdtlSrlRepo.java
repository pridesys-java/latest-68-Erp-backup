package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InReqdtlSrlRepo extends JpaRepository<InReqdtlSrl, Long>{ @Modifying
    @Query(value = "Delete  FROM IN_REQDTL_SRL\n"
            + "                  WHERE REQDTL_NO IN ( SELECT A.REQDTL_NO\n"
            + "                  FROM IN_REQDTL A, IN_REQDTL_SRL B\n"
            + "                     WHERE A.REQDTL_NO = B.REQDTL_NO\n"
            + "             AND A.REQ_NO IN (SELECT REQ_NO FROM IN_REQ WHERE REQ_NO=:REQ_NO))", nativeQuery = true)
    public void delete(@Param("REQ_NO") Long reqNo);
    
    @Modifying
    @Query(value = "DELETE FROM IN_REQDTL_SRL  WHERE REQDTL_NO=:REQDTL_NO", nativeQuery = true)
    public void deleteDtl(@Param("REQDTL_NO") Long reqDtlNo);
}