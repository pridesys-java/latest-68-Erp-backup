package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcCostdtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcCostdtlRepo extends JpaRepository<HcCostdtl, Long> {

}