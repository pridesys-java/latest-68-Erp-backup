package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrLayplanreq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrLayplanreqRepo extends JpaRepository<GrLayplanreq, Long> {
	
}