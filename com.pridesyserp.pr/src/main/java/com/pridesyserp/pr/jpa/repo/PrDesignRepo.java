package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrDesign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrDesignRepo extends JpaRepository<PrDesign, Long> {
	
}