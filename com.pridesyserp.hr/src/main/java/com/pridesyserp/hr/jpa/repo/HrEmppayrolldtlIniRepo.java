package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEmppayrolldtlIni;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Meher Dewan on 31st July 2025
 */

@Repository
public interface HrEmppayrolldtlIniRepo extends JpaRepository<HrEmppayrolldtlIni, Long> {

	@Modifying
	@Query(value = "DELETE FROM HR_EMPPAYROLLDTL_INI WHERE EMPPAYROLL_INI_NO = :EMPPAYROLL_INI_NO", nativeQuery = true)
	public void delete(@Param("EMPPAYROLL_INI_NO") Long emppayrollIniNo);

}