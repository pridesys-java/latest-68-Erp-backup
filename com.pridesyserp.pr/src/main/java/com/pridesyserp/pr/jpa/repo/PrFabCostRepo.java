package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrFabCost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrFabCostRepo extends JpaRepository<PrFabCost, Long> {

}