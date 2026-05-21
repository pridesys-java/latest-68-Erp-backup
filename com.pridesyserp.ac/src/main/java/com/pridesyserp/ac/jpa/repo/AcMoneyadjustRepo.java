package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcMoneyadjust;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcMoneyadjustRepo extends JpaRepository<AcMoneyadjust, Long>{
	
}