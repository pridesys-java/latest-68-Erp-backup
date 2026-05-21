package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEmppayrolldtl;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrEmppayrolldtlRepo extends JpaRepository<HrEmppayrolldtl, Long> {
	@Modifying
	@Query(value = "DELETE FROM HR_EMPPAYROLLDTL  WHERE EMPPAYROLL_NO=:EMPPAYROLL_NO", nativeQuery = true)
	public void delete(@Param("EMPPAYROLL_NO") Long empPayrollNo);
}