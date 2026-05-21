package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLeaveopbal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrLeaveopbalRepo extends JpaRepository<HrLeaveopbal, Long> {
	@Modifying
	@Query(value = "DELETE FROM HR_LEAVEOPBAL  WHERE MST_TRAN_NO=:MST_TRAN_NO", nativeQuery = true)
	public void delete(@Param("MST_TRAN_NO") Long mstNo);

	@Query(value = "SELECT HR_OFFICE_HOUR FROM HR_CONFIG WHERE ROWNUM = 1", nativeQuery = true)
	public Long getOfficeHour();

}