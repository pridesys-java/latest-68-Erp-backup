package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrDesignraw;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrDesignrawRepo extends JpaRepository<PrDesignraw, Long> {
	
}