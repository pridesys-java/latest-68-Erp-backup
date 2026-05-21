package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPenPayrollCategoryEle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrPenPayrollCategoryEleRepo extends JpaRepository<HrPenPayrollCategoryEle, Long>{}