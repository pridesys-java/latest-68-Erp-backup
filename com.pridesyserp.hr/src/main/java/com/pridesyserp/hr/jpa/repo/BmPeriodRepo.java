package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.BmPeriod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface BmPeriodRepo extends JpaRepository<BmPeriod, Long>{}