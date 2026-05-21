package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcInItemCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FaInItemCategoryRepoOld extends JpaRepository<AcInItemCategory, Long>{
	
}