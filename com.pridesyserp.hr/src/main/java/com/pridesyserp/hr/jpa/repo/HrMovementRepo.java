package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface HrMovementRepo extends JpaRepository<HrMovement, Long>{
    @Modifying
     @Query(value = "DELETE FROM HR_MOVEMENT WHERE ATND_NO = :ATND_NO",nativeQuery = true)
     public void delete(@Param("ATND_NO") Long attndNo);


}