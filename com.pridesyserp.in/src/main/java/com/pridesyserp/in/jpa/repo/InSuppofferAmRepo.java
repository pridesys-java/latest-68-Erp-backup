package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InSuppofferAm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InSuppofferAmRepo extends JpaRepository<InSuppofferAm, Long> {
	
}