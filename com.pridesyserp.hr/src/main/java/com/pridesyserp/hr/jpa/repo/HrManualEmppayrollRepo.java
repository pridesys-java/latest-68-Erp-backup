package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrManualEmppayroll;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrManualEmppayrollRepo extends JpaRepository<HrManualEmppayroll, Long> {
	@Modifying
	@Transactional
	@Query(value = "UPDATE  HR_MANUAL_EMPPAYROLL SET EMPPAYROLL_NO = :EMPPAYROLL_NO WHERE EMP_NO = :EMP_NO", nativeQuery = true)
	int updateManualPayroll(@Param("EMP_NO") Long empNo, @Param("EMPPAYROLL_NO") Long empPayrollNo);

	@Modifying
	@Transactional
	@Query(value = "DELETE FROM HR_MANUAL_EMPPAYROLL WHERE EMPPAYROLL_NO IS NULL", nativeQuery = true)
	void deleteHrManualEmpPayroll();

	@Query(value = "SELECT * FROM HR_MANUAL_EMPPAYROLL WHERE EMPPAYROLL_NO IS NULL", nativeQuery = true)
	public List<HrManualEmppayroll> findPayrollWhenEmpPayrollNONull();

	@Query(value = "SELECT V.* FROM HR_EMP_V V WHERE V.EMP_NO = :EMP_NO", nativeQuery = true)
	public Map getDataFromHrEmpViewByEmpNo(@Param("EMP_NO") Long empNo);

	@Query(value = "SELECT "
			+ " EL.ELEMENT_NAME, PD.EMPPAYROLLDTL_NO, PD.EMPPAYROLL_NO, PD.ELEMENT_NO, PD.AMT, "
			+ " PD.PER, PD.PERON, PD.PROVISION_MONTH, PD.ACTIVE, PD.MAX_AMT, PD.CASH_AMT, PD.CHEQUE_AMT, "
			+ " PD.CASH_RATIO, PD.CHEQUE_RATIO, PD.IS_GROSS, PD.JTPAYROLL_NO, PD.EFFECTIVE_DATE,"
			+ " PD.COMPANY_NO, PD.FLAG_FOR_AREAR, PD.PERCENT, PD.MIN_AMT, PD.END_DATE "
			+ " FROM HR_EMPPAYROLLDTL PD, HR_ELEMENT EL " + " WHERE PD.ELEMENT_NO = EL.ELEMENT_NO "
			+ " AND PD.EMPPAYROLL_NO= :EMPPAYROLL_NO", nativeQuery = true)
	public List<Object[]> getEmpPayrollDtlDataByNo(@Param("EMPPAYROLL_NO") Long empPayrollNo);

}