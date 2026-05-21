package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPayscale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrPayscaleRepo extends JpaRepository<HrPayscale, Long>{}