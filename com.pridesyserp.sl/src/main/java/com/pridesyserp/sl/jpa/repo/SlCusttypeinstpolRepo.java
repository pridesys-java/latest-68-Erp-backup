package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlCusttypeinstpol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlCusttypeinstpolRepo extends JpaRepository<SlCusttypeinstpol, Long>{@Modifying
     @Query(value = "DELETE FROM SL_CUSTTYPEINSTPOL  WHERE CUSTTYPE_NO=:CUSTTYPE_NO",nativeQuery = true)
     public void delete(@Param("CUSTTYPE_NO") Long custypeNo);
}