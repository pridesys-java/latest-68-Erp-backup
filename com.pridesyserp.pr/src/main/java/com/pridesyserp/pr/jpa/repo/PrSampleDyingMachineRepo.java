package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrSampleDyingMachine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrSampleDyingMachineRepo extends JpaRepository<PrSampleDyingMachine, Long> {

}