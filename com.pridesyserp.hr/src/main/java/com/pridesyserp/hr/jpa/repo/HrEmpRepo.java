package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEmp;
import javax.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrEmpRepo extends JpaRepository<HrEmp, Long> {
	@Modifying
	@Query(value = "UPDATE HR_EMP_IMAGE\n" + "   SET EMP_PHOTO = NULL\n"
			+ " WHERE EMP_NO = :EMP_NO", nativeQuery = true)
	public void updatePhoto(@Param("EMP_NO") Long empNo);

	@Modifying
	@Query(value = "UPDATE HR_EMP_IMAGE\n" + "   SET EMP_SIGN = NULL\n" + " WHERE EMP_NO = :EMP_NO", nativeQuery = true)
	public void updateSign(@Param("EMP_NO") Long empNo);

	@Modifying
	@Query(value = "UPDATE HR_EMP_IMAGE\n" + "   SET EMP_FINGER_PRINT = NULL\n" + " WHERE EMP_NO = :EMP_NO", nativeQuery = true)
	public void updateFingerPrint(@Param("EMP_NO") Long empNo);

	@Query(value = "SELECT * FROM HR_EMP WHERE EMP_NO = :EMP_NO", nativeQuery = true)
	HrEmp getEmpByEmpNo(@Param("EMP_NO") Long empNo);

	@Query(value = "SELECT * FROM HR_EMP WHERE EMP_ID = :EMP_ID AND ACTIVE_STAT = 1", nativeQuery = true)
	HrEmp getEmpByEmpId(@Param("EMP_ID") String empId);

	@Query(value = "SELECT EMP_NAME FROM HR_EMPLIST_V WHERE EMP_NO=:EMP_NO", nativeQuery = true)
	String getEmpNameByEmpNo(@Param("EMP_NO") Long empNo);

	@Query(value = "SELECT BU_NAME FROM HR_BU_V WHERE BU_NO=:BU_NO", nativeQuery = true)
	String getBuNameByEmpNo(@Param("BU_NO") Long empNo);

}
