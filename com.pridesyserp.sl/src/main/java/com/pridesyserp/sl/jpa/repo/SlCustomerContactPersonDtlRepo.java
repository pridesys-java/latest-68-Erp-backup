package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlCustomerContactPersonDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlCustomerContactPersonDtlRepo extends JpaRepository<SlCustomerContactPersonDtl, Long>{@Modifying
     @Query(value = "DELETE FROM SL_CUSTOMER_CONTACT_PERSON_DTL  WHERE CUSTOMER_NO=:CUSTOMER_NO",nativeQuery = true)
     public void delete(@Param("CUSTOMER_NO") Long customerNo);
}