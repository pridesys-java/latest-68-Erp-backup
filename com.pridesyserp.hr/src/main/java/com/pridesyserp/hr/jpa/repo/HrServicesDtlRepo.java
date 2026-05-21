package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrServicesDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrServicesDtlRepo extends JpaRepository<HrServicesDtl, Long>{
    @Modifying
     @Query(value = "DELETE FROM HR_SERVICES_DTL  WHERE SERVICES_NO=:SERVICES_NO",nativeQuery = true)
     public void delete(@Param("SERVICES_NO") Long spalldedNo);


}