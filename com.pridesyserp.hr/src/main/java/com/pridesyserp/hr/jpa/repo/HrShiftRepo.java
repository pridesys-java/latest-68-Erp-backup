package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrShift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrShiftRepo extends JpaRepository<HrShift, Long>{}