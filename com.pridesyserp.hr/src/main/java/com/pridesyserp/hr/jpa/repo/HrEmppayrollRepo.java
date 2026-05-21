package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEmppayroll;

import java.sql.Date;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrEmppayrollRepo extends JpaRepository<HrEmppayroll, Long> {

	@Modifying
	@Transactional
	@Query(value = "UPDATE HR_EMPPAYROLL E SET E.CASH_PAYMENT = :CASH_PAYMENT, "
			+ " E.CHEQUE_PAYMENT = :CHEQUE_PAYMENT WHERE E.EMP_NO = :EMP_NO "
			+ " AND E.EFFECTIVE_DATE = (SELECT MAX(EFFECTIVE_DATE) FROM HR_EMPPAYROLL WHERE EMP_NO = E.EMP_NO)", nativeQuery = true)
	public void updateEmpPayroll(@Param("EMP_NO") Long empNo, @Param("CASH_PAYMENT") int cashPayment,
			@Param("CHEQUE_PAYMENT") int chequePayment);

	@Query(value = "SELECT * FROM HR_EMPPAYROLL EP WHERE EP.EMP_NO = :EMP_NO "
			+ "AND EP.JOBTITLE_NO = :JOBTITLE_NO AND EP.EFFECTIVE_DATE = :JOBTITLE_DATE", nativeQuery = true)
	List<HrEmppayroll> findPayrollByJobtitleNoJobtitleDateEmpNo(@Param("JOBTITLE_NO") Long jobtitleNo,
			@Param("JOBTITLE_DATE") Date jobtitleDate, @Param("EMP_NO") Long empNo);

	@Query(value = "SELECT * FROM HR_PAYSCALE_V WHERE SCALE_NO = :SCALE_NO "
			+ " AND STEP_NO = :STEP_NO", nativeQuery = true)
	public Map<String, Object> findPayScaleByScaleNoAndStepNo(@Param("SCALE_NO") Long scaleNo,
			@Param("STEP_NO") Long stepNo);

}