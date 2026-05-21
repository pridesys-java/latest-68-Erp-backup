package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrTraining;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrTrainingRepo extends JpaRepository<HrTraining, Long>{

    @Modifying
    @Query(value = "DELETE FROM HR_TRAINING  WHERE EMP_NO=:EMP_NO", nativeQuery = true)
    public void delete(@Param("EMP_NO") Long empNo);

}
