package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrAttendance;
import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrAttendanceRepo extends JpaRepository<HrAttendance, Long> {

	@Query(value = "SELECT * FROM HR_ATTENDANCE WHERE EMP_NO = :EMP_NO AND TRUNC(ATTN_DATE) = TRUNC(:ATTN_DATE)", nativeQuery = true)
	HrAttendance getAttendanceByEmpNoAndAttnDate(@Param("EMP_NO") Long empNo, @Param("ATTN_DATE") Date attnDate);

//	@Query(value = "SELECT BMS.FG_HR1156_ATTNLOCK_CHK(:pJsonData) FROM DUAL", nativeQuery = true)
//	List<String> callFgHr1156AttnLockChk(@Param("pJsonData") String jsonData);
	
	
}