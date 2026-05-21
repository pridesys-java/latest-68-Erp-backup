package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.SlDeliveryRoll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SlDeliveryRollRepo extends JpaRepository<SlDeliveryRoll, Long> {

    @Modifying
    @Query(value = "DELETE FROM SL_DELIVERY_ROLL\n"
            + "WHERE CHALLANDTL_NO IN ( SELECT A.CHALLANDTL_NO\n"
            + "FROM SL_DELIVERY_ROLL A, SL_DELIVERY_CHALLANDTL B\n"
            + "WHERE A.CHALLANDTL_NO = B.CHALLANDTL_NO\n"
            + " AND B.CHALLAN_NO IN (SELECT CHALLAN_NO FROM SL_DELIVERY_CHALLAN WHERE CHALLAN_NO=:CHALLAN_NO))", nativeQuery = true)
    public void delete(@Param("CHALLAN_NO") Long chalanNo);

    @Modifying
    @Query(value = " DELETE FROM SL_DELIVERY_ROLL\n"
            + " WHERE CHALLANDTL_NO IN ( SELECT CHALLANDTL_NO\n"
            + "FROM SL_DELIVERY_ROLL  WHERE  CHALLANDTL_NO = :CHALLANDTL_NO)", nativeQuery = true)
    public void deleteDtl(@Param("CHALLANDTL_NO") Long chalanDtlNo);
}
