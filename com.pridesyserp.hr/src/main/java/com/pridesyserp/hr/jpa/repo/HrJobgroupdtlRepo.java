package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrJobgroupdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrJobgroupdtlRepo extends JpaRepository<HrJobgroupdtl, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_JOBGROUPDTL  WHERE JOBGROUP_NO=:JOBGROUP_NO", nativeQuery = true)
    public void delete(@Param("JOBGROUP_NO") Long jobGroupNo);

}
