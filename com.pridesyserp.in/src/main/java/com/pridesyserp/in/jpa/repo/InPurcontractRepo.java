package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPurcontract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InPurcontractRepo extends JpaRepository<InPurcontract, Long> {

    @Modifying
    @Query(value = "       UPDATE IN_PURCONTRACT\n"
            + "           SET INACTIVE_STAT = :INACTIVE_STAT\n"
            + "         WHERE    PURCONTRACT_NO = :PURCONTRACT_NO\n"
            + "               OR PURCONTRACT_NO IN\n"
            + "                      (    SELECT PURCONTRACT_NO\n"
            + "                             FROM IN_PURCONTRACT S\n"
            + "                       START WITH S.PARENTPURCONTRACT_NO =\n"
            + "                                  :PURCONTRACT_NO\n"
            + "                       CONNECT BY PRIOR S.PURCONTRACT_NO =\n"
            + "                                  S.PARENTPURCONTRACT_NO)", nativeQuery = true)
    public void updateInactiveStat(@Param("PURCONTRACT_NO") Long purContactNo, @Param("INACTIVE_STAT") Long inactiveStat);
}
