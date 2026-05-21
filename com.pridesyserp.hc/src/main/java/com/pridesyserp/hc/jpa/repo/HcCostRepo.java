package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcCost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcCostRepo extends JpaRepository<HcCost, Long> {

}