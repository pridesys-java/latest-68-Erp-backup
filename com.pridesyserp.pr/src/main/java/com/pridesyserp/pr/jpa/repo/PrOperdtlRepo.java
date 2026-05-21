package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrOperdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrOperdtlRepo extends JpaRepository<PrOperdtl, Long> {
	
}