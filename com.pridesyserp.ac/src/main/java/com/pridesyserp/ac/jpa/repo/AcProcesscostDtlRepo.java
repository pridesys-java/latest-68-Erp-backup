package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcProcesscostdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Md. Meher Dewan
 */

@Repository
public interface AcProcesscostDtlRepo extends JpaRepository<AcProcesscostdtl, Long>{
	
}