package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlIndIndentdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SlIndIndentdtlRepo extends JpaRepository<SlIndIndentdtl, Long>{
	@Query(value = "SELECT F_PKNO('SL_IND_INDENTDTL','INDDTL_NO') FROM DUAL",nativeQuery = true)
	public Long getIndentdtlPk();
}