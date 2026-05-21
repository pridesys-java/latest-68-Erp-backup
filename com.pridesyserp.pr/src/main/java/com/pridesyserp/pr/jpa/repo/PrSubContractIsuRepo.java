package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrSubContractIsu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrSubContractIsuRepo extends JpaRepository<PrSubContractIsu, Long> {
	
}