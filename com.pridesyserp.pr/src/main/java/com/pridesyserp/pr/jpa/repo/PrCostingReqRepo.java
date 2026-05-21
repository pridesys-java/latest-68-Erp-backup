package com.pridesyserp.pr.jpa.repo;

import com.pridesyserp.pr.jpa.entity.PrCostingReq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrCostingReqRepo extends JpaRepository<PrCostingReq, Long> {

}