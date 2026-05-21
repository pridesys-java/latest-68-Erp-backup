package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.PrSetupProcess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcPrSetupProcessRepo extends JpaRepository<PrSetupProcess, Long> {

}