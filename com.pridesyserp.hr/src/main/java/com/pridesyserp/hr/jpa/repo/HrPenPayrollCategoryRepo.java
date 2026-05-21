package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPenPayrollCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrPenPayrollCategoryRepo extends JpaRepository<HrPenPayrollCategory, Long>{}