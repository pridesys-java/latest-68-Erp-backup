package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrReqdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface HrReqdtlRepo extends JpaRepository<HrReqdtl, Long>{

@Modifying
     @Query(value = "DELETE FROM HR_REQDTL  WHERE REQ_NO=:REQ_NO",nativeQuery = true)
     public void delete(@Param("REQ_NO") Long reqNo);


}