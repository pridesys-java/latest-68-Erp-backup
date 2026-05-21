package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrOvertimepol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrOvertimepolRepo extends JpaRepository<HrOvertimepol, Long>{}