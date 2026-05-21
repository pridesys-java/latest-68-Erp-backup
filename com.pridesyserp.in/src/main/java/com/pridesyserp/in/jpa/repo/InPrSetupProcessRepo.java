package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPrSetupProcess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InPrSetupProcessRepo extends JpaRepository<InPrSetupProcess, Long> {

}