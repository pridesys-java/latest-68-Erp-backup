package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.SlDeliveryChallandtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlDeliveryChallandtlRepo extends JpaRepository<SlDeliveryChallandtl, Long>{
    
@Modifying
    @Query(value = "DELETE FROM SL_DELIVERY_CHALLANDTL  WHERE CHALLAN_NO=:CHALLAN_NO", nativeQuery = true)
    public void delete(@Param("CHALLAN_NO") Long chalanNo);
    
}
