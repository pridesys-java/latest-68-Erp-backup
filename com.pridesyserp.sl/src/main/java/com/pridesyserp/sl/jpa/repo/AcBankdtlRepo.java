package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.AcBankdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcBankdtlRepo extends JpaRepository<AcBankdtl, Long>{
	
}