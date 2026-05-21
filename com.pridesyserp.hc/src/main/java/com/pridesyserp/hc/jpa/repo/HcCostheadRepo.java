package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcCosthead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcCostheadRepo extends JpaRepository<HcCosthead, Long> {

}