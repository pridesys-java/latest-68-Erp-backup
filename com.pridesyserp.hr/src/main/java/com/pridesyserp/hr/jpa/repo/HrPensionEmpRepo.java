package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPensionEmp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrPensionEmpRepo extends JpaRepository<HrPensionEmp, Long>{}