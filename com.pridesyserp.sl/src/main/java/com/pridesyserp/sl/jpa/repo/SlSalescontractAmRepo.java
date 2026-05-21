package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlSalescontractAm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlSalescontractAmRepo extends JpaRepository<SlSalescontractAm, Long> {

    @Modifying
    @Query(value = "UPDATE SL_SALESCONTRACT_AM\n"
            + "SET UD_RCV = :UD_RCV\n"
            + "WHERE CONTRACT_AM_NO = :CONTRACT_AM_NO", nativeQuery = true)
    public void updateSalesContact(@Param("UD_RCV") Long udRcv, @Param("CONTRACT_AM_NO") Long contactAmNo);
}
