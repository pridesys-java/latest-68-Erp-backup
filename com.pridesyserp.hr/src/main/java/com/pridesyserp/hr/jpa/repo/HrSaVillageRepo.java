package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSaVillage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrSaVillageRepo extends JpaRepository<HrSaVillage, Long>{@Modifying
     @Query(value = "DELETE FROM SA_VILLAGE  WHERE UNION_NO=:UNION_NO",nativeQuery = true)
     public void deleteVillage(@Param("UNION_NO") Long unionNo);
}