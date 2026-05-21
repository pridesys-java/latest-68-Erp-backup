package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrFsgratutyruleDuraSlab;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrFsgratutyruleDuraSlabRepo extends JpaRepository<HrFsgratutyruleDuraSlab, Long> {

	@Modifying
	@Query(value = "DELETE FROM HR_FSGRATUITYRULE_DURA_SLAB WHERE GRATUITYRULE_NO IN "
			+ " (SELECT GRATUITYRULE_NO FROM HR_FSGRATUITYRULE WHERE FS_NO = :FS_NO AND JOBTITLE_NO = :JOBTITLE_NO)", nativeQuery = true)
	public void delete(@Param("FS_NO") Long empNo, @Param("JOBTITLE_NO") Long jobtitleNo);

}
