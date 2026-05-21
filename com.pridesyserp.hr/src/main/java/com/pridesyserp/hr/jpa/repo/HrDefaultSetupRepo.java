package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrDefaultSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrDefaultSetupRepo extends JpaRepository<HrDefaultSetup, Long> {

}