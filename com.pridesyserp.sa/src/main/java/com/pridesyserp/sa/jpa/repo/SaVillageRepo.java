package com.pridesyserp.sa.jpa.repo;

import com.pridesyserp.sa.jpa.entity.SaVillage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SaVillageRepo extends JpaRepository<SaVillage, Long>{
@Modifying
     @Query(value = "DELETE FROM SA_VILLAGE  WHERE UNION_NO=:UNION_NO",nativeQuery = true)
     public void deleteVillage(@Param("UNION_NO") Long unionNo);
}