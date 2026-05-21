package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPolemp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrPolempRepo extends JpaRepository<HrPolemp, Long>{ @Modifying
     @Query(value = "UPDATE HR_POLEMP\n"
            + "   SET DESCR = :DESCR\n"
            + " WHERE POLEMP_NO = :POLEMP_NO", nativeQuery = true)
    public void updateDescr(@Param("POLEMP_NO") Long polEmpNo,@Param("DESCR") String descr);
    
    
        @Modifying
    @Query(value = "DELETE FROM HR_POLEMP  WHERE POLEMPMASTER_NO=:POLEMPMASTER_NO", nativeQuery = true)
    public void delete(@Param("POLEMPMASTER_NO") Long mstNo);
}