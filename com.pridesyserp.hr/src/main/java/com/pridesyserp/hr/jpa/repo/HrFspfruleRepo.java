package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrFspfrule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrFspfruleRepo extends JpaRepository<HrFspfrule, Long> {

	@Modifying
	@Query(value = "DELETE FROM HR_FSPFRULE WHERE FS_NO = :FS_NO AND JOBTITLE_NO = :JOBTITLE_NO", nativeQuery = true)
	public void delete(@Param("FS_NO") Long fsNo, @Param("JOBTITLE_NO") Long jobtitleNo);

}
