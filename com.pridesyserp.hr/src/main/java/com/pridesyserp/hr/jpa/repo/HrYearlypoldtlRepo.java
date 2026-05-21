package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrYearlypoldtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrYearlypoldtlRepo extends JpaRepository<HrYearlypoldtl, Long>{
     @Modifying
     @Query(value = "DELETE FROM HR_YEARLYPOLDTL  WHERE YEARLYPOL_NO=:YEARLYPOL_NO",nativeQuery = true)
     public void delete(@Param("YEARLYPOL_NO") Long yearlyPolNo);
}
