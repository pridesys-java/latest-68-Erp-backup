package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrSampledyingSpecialFinish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrSampledyingSpecialFinishRepo extends JpaRepository<PrSampledyingSpecialFinish, Long> {
	
}