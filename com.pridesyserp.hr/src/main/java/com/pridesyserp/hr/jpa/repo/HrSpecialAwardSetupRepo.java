package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrSpecialAwardSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrSpecialAwardSetupRepo extends JpaRepository<HrSpecialAwardSetup, Long>{

}