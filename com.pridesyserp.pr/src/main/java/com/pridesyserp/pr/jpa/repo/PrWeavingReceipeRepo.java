package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrWeavingReceipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrWeavingReceipeRepo extends JpaRepository<PrWeavingReceipe, Long> {
	
}