package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlNegodocdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SlNegodocdtlRepo extends JpaRepository<SlNegodocdtl, Long> {

    @Modifying
    @Query(value = "DELETE FROM SL_NEGODOCDTL  WHERE NEGOTIATION_NO=:NEGOTIATION_NO", nativeQuery = true)
    public void delete(@Param("NEGOTIATION_NO") Long negoNo);
}
