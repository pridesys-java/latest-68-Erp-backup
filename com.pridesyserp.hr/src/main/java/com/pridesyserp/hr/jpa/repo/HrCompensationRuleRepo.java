package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrCompensationRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrCompensationRuleRepo extends JpaRepository<HrCompensationRule, Long>{}