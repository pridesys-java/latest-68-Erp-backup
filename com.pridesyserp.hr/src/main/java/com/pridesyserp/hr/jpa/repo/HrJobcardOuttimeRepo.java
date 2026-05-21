package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrJobcardOuttime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrJobcardOuttimeRepo extends JpaRepository<HrJobcardOuttime, Long>{}