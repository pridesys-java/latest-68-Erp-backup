package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.InReqdtlSrl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrInReqdtlSrlRepo extends JpaRepository<InReqdtlSrl, Long> {
	
}