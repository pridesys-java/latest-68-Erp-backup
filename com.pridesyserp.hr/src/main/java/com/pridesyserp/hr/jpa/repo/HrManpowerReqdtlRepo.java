package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrManpowerReqdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrManpowerReqdtlRepo extends JpaRepository<HrManpowerReqdtl, Long> {

    @Modifying
    @Query(value = "UPDATE HR_MANPOWER_REQDTL SET APP_MANPOWER=:APP_MANPOWER,REASON=:REASON  WHERE MANPOWERREQDTL_NO=:MANPOWERREQDTL_NO", nativeQuery = true)
    public void updateManpoweReq(@Param("MANPOWERREQDTL_NO") Long MANPOWERREQDTL_NO, @Param("APP_MANPOWER") Long APP_MANPOWER, @Param("REASON") String REASON);
     
    @Modifying
     @Query(value = "DELETE FROM HR_MANPOWER_REQDTL  WHERE MANPOWERREQ_NO=:MANPOWERREQ_NO",nativeQuery = true)
     public void delete(@Param("MANPOWERREQ_NO") Long manpowerReqNo);
}
