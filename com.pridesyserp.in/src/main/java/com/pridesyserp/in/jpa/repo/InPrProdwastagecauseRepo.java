package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPrProdwastagecause;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InPrProdwastagecauseRepo extends JpaRepository<InPrProdwastagecause, Long>{
	
}