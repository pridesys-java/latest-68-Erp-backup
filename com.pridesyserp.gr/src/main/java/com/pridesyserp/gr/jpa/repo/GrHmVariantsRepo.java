package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrHmVariants;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GrHmVariantsRepo extends JpaRepository<GrHmVariants, Long> {

	@Query(value = " SELECT S_GR_HM_VARIANTS.NEXTVAL FROM DUAL ", nativeQuery = true)
	Long getPrimaryKey();

}