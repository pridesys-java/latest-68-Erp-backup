package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InLcInvCost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InLcInvCostRepo extends JpaRepository<InLcInvCost, Long> {

}