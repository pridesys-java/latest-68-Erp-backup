package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrExitchecklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrExitchecklistRepo extends JpaRepository<HrExitchecklist, Long> {

}
