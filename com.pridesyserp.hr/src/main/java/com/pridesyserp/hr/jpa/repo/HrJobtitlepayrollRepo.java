package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrJobtitlepayroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrJobtitlepayrollRepo extends JpaRepository<HrJobtitlepayroll, Long>{
@Modifying
     @Query(value = "DELETE FROM HR_JOBTITLEPAYROLL  WHERE SCALE_NO=:SCALE_NO",nativeQuery = true)
     public void delete(@Param("SCALE_NO") Long scaleNo);
}