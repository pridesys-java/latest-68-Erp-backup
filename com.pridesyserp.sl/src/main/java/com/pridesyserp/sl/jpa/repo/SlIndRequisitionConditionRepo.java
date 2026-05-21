package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlIndRequisitionCondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlIndRequisitionConditionRepo extends JpaRepository<SlIndRequisitionCondition, Long>{
	
}