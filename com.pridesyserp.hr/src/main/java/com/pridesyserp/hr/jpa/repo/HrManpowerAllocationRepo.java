package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrManpowerAllocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrManpowerAllocationRepo extends JpaRepository<HrManpowerAllocation, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_MANPOWER_ALLOCATION  WHERE ALLOCATION_MST_NO=:ALLOCATION_MST_NO", nativeQuery = true)
    public void delete(@Param("ALLOCATION_MST_NO") Long allocationstNo);
}
