package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrExperience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrExperienceRepo extends JpaRepository<HrExperience, Long>{

@Modifying
     @Query(value = "DELETE FROM HR_EXPERIENCE  WHERE EMP_NO=:EMP_NO",nativeQuery = true)
     public void delete(@Param("EMP_NO") Long empNo);


}