package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrDurationpol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface HrDurationpolRepo extends JpaRepository<HrDurationpol, Long>{@Modifying
     @Query(value = "DELETE FROM HR_DURATIONPOL  WHERE MASTER_POL_NO=:MASTER_POL_NO",nativeQuery = true)
     public void delete(@Param("MASTER_POL_NO") Long mstNo);


}