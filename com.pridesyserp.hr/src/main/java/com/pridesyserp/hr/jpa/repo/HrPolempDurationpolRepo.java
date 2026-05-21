package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPolempDurationpol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrPolempDurationpolRepo extends JpaRepository<HrPolempDurationpol, Long> {

    @Modifying
    @Query(value = "DELETE FROM HR_POLEMP_DURATIONPOL  WHERE POLEMPMASTER_NO=:POLEMPMASTER_NO", nativeQuery = true)
    public void delete(@Param("POLEMPMASTER_NO") Long mstNo);

}
