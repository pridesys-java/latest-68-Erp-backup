package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlCusttypeDiscountPol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlCusttypeDiscountPolRepo extends JpaRepository<SlCusttypeDiscountPol, Long>{@Modifying
     @Query(value = "DELETE FROM SL_CUSTTYPE_DISCOUNT_POL  WHERE CUSTTYPE_NO=:CUSTTYPE_NO",nativeQuery = true)
     public void delete(@Param("CUSTTYPE_NO") Long custypeNo);
}