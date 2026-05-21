package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrIncrement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrIncrementRepo extends JpaRepository<HrIncrement, Long>{}