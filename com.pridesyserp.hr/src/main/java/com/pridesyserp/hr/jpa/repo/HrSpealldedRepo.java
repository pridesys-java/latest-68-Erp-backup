package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSpeallded;
import java.util.List;
import java.util.Map;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrSpealldedRepo extends JpaRepository<HrSpeallded, Long> {
	
	@Query(value = "SELECT A.EMP_NO,"
			+ "       A.JOIN_DATE,"
			+ "       K_HR_PAYROLL.F_EMP_BASIC (A.EMP_NO, SYSDATE)     CURRENT_BASIC,"
			+ "       A.COMPANY_NO,"
			+ "       A.SS_OG_NO,"
			+ "       B.EMP_NAME_ID,"
			+ "       B.JOBTITLE,"
			+ "       B.BU_NAME,"
			+ "       K_HR_PAYROLL.F_EMP_GROSS (A.EMP_NO, SYSDATE)     CURRENT_GROSS"
			+ " 	  FROM HR_EMP A, HR_EMP_BASIC_V B"
			+ " 	  WHERE A.EMP_NO = B.EMP_NO "
			+ "		  AND A.COMPANY_NO = :companyNo"	
			+ "		  AND B.EMP_ID =   :empId", nativeQuery = true)
	List<Map<String, Object>> findHrEmpDataById(@Param("empId") Object empId, @Param("companyNo") Object companyNo);


}