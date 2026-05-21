package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPurcondocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InPurcondocumentRepo extends JpaRepository<InPurcondocument, Long> {

    @Modifying
    @Query(value = "DELETE FROM IN_PURCONDOCUMENT  WHERE BILL_NO=:BILL_NO", nativeQuery = true)
    public void delete(@Param("BILL_NO") Long billNo);
}
