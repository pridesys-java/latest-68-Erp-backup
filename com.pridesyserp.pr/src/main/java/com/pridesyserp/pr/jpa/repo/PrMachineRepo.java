package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrMachine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrMachineRepo extends JpaRepository<PrMachine, Long> {
	
}