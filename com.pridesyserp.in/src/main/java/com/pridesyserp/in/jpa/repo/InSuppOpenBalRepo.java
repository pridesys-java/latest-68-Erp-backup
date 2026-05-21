package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InSuppOpenBal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InSuppOpenBalRepo extends JpaRepository<InSuppOpenBal, Long>{@Modifying
    @Query(value = "DELETE FROM IN_SUPP_OPEN_BAL  WHERE SUPPLIER_NO=:SUPPLIER_NO", nativeQuery = true)
    public void delete(@Param("SUPPLIER_NO") Long supplierNo);
}