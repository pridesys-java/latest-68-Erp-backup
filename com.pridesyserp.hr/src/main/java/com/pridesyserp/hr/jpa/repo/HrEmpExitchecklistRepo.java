package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEmpExitchecklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrEmpExitchecklistRepo extends JpaRepository<HrEmpExitchecklist, Long> {

}
