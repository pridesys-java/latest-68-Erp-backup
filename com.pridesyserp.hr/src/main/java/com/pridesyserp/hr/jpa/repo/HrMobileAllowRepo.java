package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrMobileAllow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrMobileAllowRepo extends JpaRepository<HrMobileAllow, Long>{}