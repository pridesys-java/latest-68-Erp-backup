package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlIndIndent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface SlIndIndentRepo extends JpaRepository<SlIndIndent, Long>{
	@Query(value = "SELECT F_PKNO('SL_IND_INDENT','IND_NO') FROM DUAL",nativeQuery = true)
	public Long getIndentPk();
}