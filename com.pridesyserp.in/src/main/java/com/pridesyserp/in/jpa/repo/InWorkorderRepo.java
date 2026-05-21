package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InWorkorder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InWorkorderRepo extends JpaRepository<InWorkorder, Long>{
    @Modifying
    @Query(value = "UPDATE  IN_WORKORDER SET DISCOUNT_AMOUNT=:DISCOUNT_AMOUNT\n" +
"  WHERE WO_NO=:WO_NO", nativeQuery = true)
    public void updateDiscpuntAmount(@Param("WO_NO") Long woNo,@Param("DISCOUNT_AMOUNT") Double discountAmount);
}