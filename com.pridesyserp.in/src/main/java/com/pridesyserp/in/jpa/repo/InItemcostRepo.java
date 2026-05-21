package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemcost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InItemcostRepo extends JpaRepository<InItemcost, Long> {

    @Modifying
    @Query(value = "DELETE FROM IN_ITEMCOST  WHERE PURCONTRACT_NO=:PURCONTRACT_NO", nativeQuery = true)
    public void delete(@Param("PURCONTRACT_NO") Long purContactNo);

    @Modifying
    @Query(value = "Delete  FROM IN_ITEMCOST\n"
            + "           WHERE ITEM_NO IN ( SELECT A.ITEM_NO\n"
            + "          FROM IN_PURCONTRACTDTL A, IN_ITEMCOST B\n"
            + "            WHERE A.ITEM_NO = B.ITEM_NO\n"
            + "     AND A.PURCONTDTL_NO IN (SELECT PURCONTDTL_NO FROM IN_PURCONTRACTDTL WHERE PURCONTDTL_NO=:PURCONTDTL_NO))", nativeQuery = true)
    public void deleteDtl(@Param("PURCONTDTL_NO") Long purcountDtlNo);

    @Modifying
    @Query(value = "DELETE FROM IN_ITEMCOST  WHERE WO_NO=:WO_NO", nativeQuery = true)
    public void deleteByWo(@Param("WO_NO") Long woNo);

}
