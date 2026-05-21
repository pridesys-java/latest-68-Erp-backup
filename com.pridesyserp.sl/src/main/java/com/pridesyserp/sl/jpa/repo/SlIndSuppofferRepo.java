package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlIndSuppoffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlIndSuppofferRepo extends JpaRepository<SlIndSuppoffer, Long>{
	
}