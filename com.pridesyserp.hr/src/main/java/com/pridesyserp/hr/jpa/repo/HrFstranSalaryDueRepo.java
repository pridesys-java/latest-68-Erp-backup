package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrFstrnSalaryDue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrFstranSalaryDueRepo extends JpaRepository<HrFstrnSalaryDue, Long> {

}
