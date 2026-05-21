package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrFsgratuityrule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrFsgratuityruleRepo extends JpaRepository<HrFsgratuityrule, Long> {

	@Modifying
	@Query(value = "DELETE FROM HR_FSGRATUITYRULE WHERE FS_NO = :FS_NO AND JOBTITLE_NO = :JOBTITLE_NO", nativeQuery = true)
	public void delete(@Param("FS_NO") Long fsNo, @Param("JOBTITLE_NO") Long jobtitleNo);

}
