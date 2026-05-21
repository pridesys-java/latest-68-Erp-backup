package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlLoanDelivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlLoanDeliveryRepo extends JpaRepository<SlLoanDelivery, Long>{
 @Modifying
    @Query(value = "DELETE FROM SL_LOAN_DELIVERY  WHERE SO_NO=:SO_NO", nativeQuery = true)
    public void delete(@Param("SO_NO") Long soNo);
}
