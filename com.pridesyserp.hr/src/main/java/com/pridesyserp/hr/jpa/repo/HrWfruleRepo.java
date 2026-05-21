package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrWfrule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrWfruleRepo extends JpaRepository<HrWfrule, Long>{}