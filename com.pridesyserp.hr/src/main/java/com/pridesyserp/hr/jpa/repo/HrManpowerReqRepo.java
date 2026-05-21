package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrManpowerReq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrManpowerReqRepo extends JpaRepository<HrManpowerReq, Long>{
@Modifying
     @Query(value = "UPDATE HR_MANPOWER_REQ SET REQ_TYPE=:REQ_TYPE  WHERE MANPOWERREQ_NO=:MANPOWERREQ_NO",nativeQuery = true)
     public void updateManpoweReq(@Param("MANPOWERREQ_NO") Long MANPOWERREQ_NO,@Param("REQ_TYPE") String REQ_TYPE);


}