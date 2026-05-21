package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlIndOthercondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlIndOtherconditionRepo extends JpaRepository<SlIndOthercondition, Long>{
	
}