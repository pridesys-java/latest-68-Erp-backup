package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcCostrate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcCostrateRepo extends JpaRepository<HcCostrate, Long> {

}