package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSchedulepol;
import java.sql.Date;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrSchedulepolRepo extends JpaRepository<HrSchedulepol, Long> {

	@Modifying
	@Query(value = "UPDATE  HR_SCHEDULEPOL SET SHIFT_NO=:SHIFT_NO WHERE SCHDPOL_NO=:SCHDPOL_NO\n"
			+ "AND EMP_NO = :EMP_NO\n" + "                  AND SCHEDULE_DATE = :SCHEDULE_DATE", nativeQuery = true)
	public void update(@Param("SCHDPOL_NO") Long schdpolNo, @Param("EMP_NO") Long empNo,
			@Param("SCHEDULE_DATE") Date scheduleDate, @Param("SHIFT_NO") Long shiftNo);

	@Modifying
	@Query(value = "UPDATE HR_SCHEDULEPOL\n" + " SET SHIFT_NO = :SHIFT_NO,\n" + "     SCHEDULE_DATE = :SCHEDULE_DATE\n"
			+ " WHERE EMP_NO = :EMP_NO\n" + "   AND SCHDPOL_NO = :SCHDPOL_NO", nativeQuery = true)
	public void updateInterchange(@Param("SCHDPOL_NO") Long schdpolNo, @Param("EMP_NO") Long empNo,
			@Param("SCHEDULE_DATE") Date scheduleDate, @Param("SHIFT_NO") Long shiftNo);

	@Modifying
	@Transactional
	@Query(value = "UPDATE HR_SCHEDULEPOL SET ACTIVE_STATE = 1 "
			+ "WHERE EMP_NO = :EMP_NO AND TRUNC(SCHEDULE_DATE) = :CAL_DT", nativeQuery = true)
	public void updateSchedulePol(@Param("EMP_NO") Long empNo, @Param("CAL_DT") Date scheduleDate);

	@Modifying
	@Query(value = "UPDATE HR_DAY_STAT_SYNC SET STAT_SYNC = 1 "
			+ "WHERE EMP_NO = :EMP_NO AND TRUNC(CAL_DT) = :CAL_DT", nativeQuery = true)
	public void updateDayStatSync(@Param("EMP_NO") Long empNo, @Param("CAL_DT") Date scheduleDate);

}
