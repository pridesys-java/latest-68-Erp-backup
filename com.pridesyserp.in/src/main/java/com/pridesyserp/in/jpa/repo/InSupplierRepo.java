package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InSupplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InSupplierRepo extends JpaRepository<InSupplier, Long>{
    @Modifying
    @Query(value = "UPDATE AC_CHART A\n"
            + "            SET    A.ACC_NAME = :SUPPLIER\n"
            + "            WHERE  A.ACC_NO   = :ACC_NO", nativeQuery = true)
    public void updateAcChart(@Param("SUPPLIER") String supplier,@Param("ACC_NO") Long accNo);
}
