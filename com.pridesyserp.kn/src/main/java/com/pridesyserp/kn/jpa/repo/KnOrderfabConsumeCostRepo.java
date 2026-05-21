package com.pridesyserp.kn.jpa.repo;

import com.pridesyserp.kn.jpa.entity.GrOrderfabConsumeCost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KnOrderfabConsumeCostRepo extends JpaRepository<GrOrderfabConsumeCost, Long> {
}