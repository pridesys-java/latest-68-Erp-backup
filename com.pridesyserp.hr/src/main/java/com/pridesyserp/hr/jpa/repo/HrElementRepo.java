package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrElement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HrElementRepo extends JpaRepository<HrElement, Long>{}