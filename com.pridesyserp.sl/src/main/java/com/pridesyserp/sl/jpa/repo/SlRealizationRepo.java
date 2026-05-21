package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlRealization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface SlRealizationRepo extends JpaRepository<SlRealization, Long>{
  @Modifying
    @Query(value = "DELETE FROM SL_REALIZATION  WHERE NEGOTIATION_NO=:NEGOTIATION_NO", nativeQuery = true)
    public void delete(@Param("NEGOTIATION_NO") Long negoNo);
}