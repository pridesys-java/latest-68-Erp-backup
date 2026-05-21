package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSalaryAllowDed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrSalaryAllowDedRepo extends JpaRepository<HrSalaryAllowDed, Long>{}