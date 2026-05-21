package com.pridesyserp.hc.jpa.repo;

import com.pridesyserp.hc.jpa.entity.HcBuyerseason;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HcBuyerseasonRepo extends JpaRepository<HcBuyerseason, Long> {

}