package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrServiceaprvDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrServiceaprvDtlRepo extends JpaRepository<HrServiceaprvDtl, Long>{
    @Modifying
     @Query(value = "DELETE FROM HR_SERVICEAPRV_DTL  WHERE SERVICEAPRV_NO=:SERVICEAPRV_NO",nativeQuery = true)
     public void delete(@Param("SERVICEAPRV_NO") Long serviceprvNo);
}