package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrFgformuladtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrFgformuladtlRepo extends JpaRepository<PrFgformuladtl, Long> {
	
}