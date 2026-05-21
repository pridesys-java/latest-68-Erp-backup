package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.PfFinalSettlement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PfFinalSettlementRepo extends JpaRepository<PfFinalSettlement, Long>{}