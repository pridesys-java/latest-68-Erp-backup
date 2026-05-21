package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEduarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrEduareaRepo extends JpaRepository<HrEduarea, Long>{}