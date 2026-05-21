package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrShiftdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrShiftdtlRepo extends JpaRepository<HrShiftdtl, Long>{
     @Modifying
     @Query(value = "DELETE FROM HR_SHIFTDTL  WHERE SHIFT_NO=:SHIFT_NO",nativeQuery = true)
     public void delete(@Param("SHIFT_NO") Long shiftNo);


}