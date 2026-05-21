package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPensionRelative;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrPensionRelativeRepo extends JpaRepository<HrPensionRelative, Long>{}