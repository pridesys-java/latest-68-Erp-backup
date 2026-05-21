package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrFstran;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrFstranRepo extends JpaRepository<HrFstran, Long> {

	@Modifying
	@Query(value = "UPDATE  HR_EMP SET ACTIVE_STAT=:ACTIVE_STAT WHERE EMP_NO=:EMP_NO", nativeQuery = true)
	public void updateHrEmp(@Param("EMP_NO") Long empNo, @Param("ACTIVE_STAT") Long activeStat);

}
