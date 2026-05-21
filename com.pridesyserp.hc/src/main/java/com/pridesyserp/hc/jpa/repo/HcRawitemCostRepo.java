package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcRawitemCost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcRawitemCostRepo extends JpaRepository<HcRawitemCost, Long> {

}