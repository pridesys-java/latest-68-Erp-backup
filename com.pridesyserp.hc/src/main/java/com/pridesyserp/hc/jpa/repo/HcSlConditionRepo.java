package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.SlCondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcSlConditionRepo extends JpaRepository<SlCondition, Long> {

}