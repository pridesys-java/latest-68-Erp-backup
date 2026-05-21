package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrHolidaySalPol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrHolidaySalPolRepo extends JpaRepository<HrHolidaySalPol, Long>{}