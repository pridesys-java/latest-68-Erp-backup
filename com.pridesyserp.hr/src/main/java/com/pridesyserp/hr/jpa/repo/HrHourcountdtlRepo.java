package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrHourcountdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrHourcountdtlRepo extends JpaRepository<HrHourcountdtl, Long>{}