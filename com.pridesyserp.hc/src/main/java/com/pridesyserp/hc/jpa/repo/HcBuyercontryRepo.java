package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcBuyercontry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcBuyercontryRepo extends JpaRepository<HcBuyercontry, Long> {

}