package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEmpAdditionalTitle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrEmpAdditionalTitleRepo extends JpaRepository<HrEmpAdditionalTitle, Long> {
}